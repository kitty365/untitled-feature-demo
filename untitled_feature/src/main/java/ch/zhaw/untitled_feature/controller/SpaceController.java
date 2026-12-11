package ch.zhaw.untitled_feature.controller;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import ch.zhaw.untitled_feature.model.Artist;
import ch.zhaw.untitled_feature.model.Message;
import ch.zhaw.untitled_feature.model.Space;
import ch.zhaw.untitled_feature.repository.ArtistRepository;
import ch.zhaw.untitled_feature.repository.MessageRepository;
import ch.zhaw.untitled_feature.repository.SpaceRepository;
import ch.zhaw.untitled_feature.service.FileService;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/space")
public class SpaceController {

    @Autowired
    private SpaceRepository spaceRepository;
    @Autowired
    private ArtistRepository artistRepository;
    @Autowired
    private MessageRepository messageRepository;
    @Autowired
    private FileService fileService;

    // --- HUB ÜBERSICHT ---
    @GetMapping
    public String listSpaces(@RequestParam(value = "q", required = false) String query,
            Model model,
            HttpSession session) {
        Long loggedInId = (Long) session.getAttribute("loggedInArtistId");

        // 1. Redirect mit targetUrl, falls nicht eingeloggt
        if (loggedInId == null) {
            return "redirect:/artists/login?targetUrl=/space";
        }

        Artist me = artistRepository.findById(loggedInId).orElseThrow();
        List<Space> mySpaces = spaceRepository.findByMembers_Id(loggedInId);

        // 2. Benachrichtigungs-Logik für die Navbar und Kacheln
        model.addAttribute("spaces", mySpaces);
        model.addAttribute("lastCheck", me.getLastActivityCheck());
        model.addAttribute("messageRepo", messageRepository);

        if (query != null && !query.isEmpty()) {
            model.addAttribute("foundArtists", artistRepository.findByArtistNameContainingIgnoreCase(query));
        }
        model.addAttribute("query", query);

        return "space";
    }

    // --- SPACE ERSTELLEN ---

    @PostMapping("/create")
    public String createSpace(@RequestParam String title,
            @RequestParam(required = false) List<Long> partnerIds, // Hier: required = false
            HttpSession session) {
        Long loggedInId = (Long) session.getAttribute("loggedInArtistId");
        if (loggedInId == null)
            return "redirect:/artists/login";

        Artist loggedInArtist = artistRepository.findById(loggedInId).orElseThrow();

        Space newSpace = new Space();
        newSpace.setTitle(title);
        newSpace.addMember(loggedInArtist);

        // Nur loopen, wenn auch wirklich Partner ausgewählt wurden
        if (partnerIds != null) {
            for (Long pId : partnerIds) {
                artistRepository.findById(pId).ifPresent(newSpace::addMember);
            }
        }

        spaceRepository.save(newSpace);
        return "redirect:/space";
    }

    // --- SPACE DETAIL ---
    @GetMapping("/{id}")
    public String viewSpace(@PathVariable Long id, Model model, HttpSession session) {
        Long loggedInId = (Long) session.getAttribute("loggedInArtistId");
        if (loggedInId == null)
            return "redirect:/artists/login";

        Artist me = artistRepository.findById(loggedInId).orElseThrow();
        Space space = spaceRepository.findById(id).orElseThrow();

        // SECURITY: Prüfen ob Mitglied
        if (!space.getMembers().contains(me)) {
            return "redirect:/space";
        }

        // 3. Zeitstempel aktualisieren: User liest gerade den Space -> Punkt weg
        me.setLastActivityCheck(LocalDateTime.now());
        artistRepository.save(me);

        // Messages laden und senderName für alte Messages setzen (Migration)
        List<Message> messages = messageRepository.findBySpaceIdOrderBySentAtAsc(id);
        for (Message msg : messages) {
            if (msg.getSenderName() == null && msg.getSender() != null) {
                msg.setSenderName(msg.getSender().getArtistName());
                messageRepository.save(msg);
            }
        }

        model.addAttribute("space", space);
        model.addAttribute("messages", messages);
        model.addAttribute("currentUser", me);
        model.addAttribute("hasUnread", hasUnreadMessages(loggedInId)); // Status für Navbar

        return "space_detail";
    }

    // --- SEND MESSAGE / MP3 ---
    @PostMapping("/{id}/send")
    public String sendMessage(@PathVariable Long id,
            @RequestParam String content,
            @RequestParam("file") MultipartFile file,
            HttpSession session) throws IOException {

        Long loggedInId = (Long) session.getAttribute("loggedInArtistId");
        if (loggedInId == null)
            return "redirect:/artists/login";

        Artist loggedInArtist = artistRepository.findById(loggedInId).orElseThrow();
        Space space = spaceRepository.findById(id).orElseThrow();

        Message msg = new Message();
        msg.setContent(content);
        msg.setSpace(space);
        msg.setSentAt(LocalDateTime.now());
        msg.setSender(loggedInArtist);
        msg.setSenderName(loggedInArtist.getArtistName()); // Name speichern für spätere Anzeige

        if (file != null && !file.isEmpty()) {
            try {
                // KORREKTUR: Wir nehmen direkt den String, den der Service liefert.
                // Kein manuelles "/uploads/" mehr dazwischenschieben!
                String fileUrl = fileService.saveFile(file);
                msg.setFileUrl(fileUrl);
                msg.setFileName(file.getOriginalFilename());
            } catch (Exception e) {
                System.err.println("Upload im Space fehlgeschlagen: " + e.getMessage());
            }
        }

        messageRepository.save(msg);
        return "redirect:/space/" + id;
    }

    // --- SEARCH FOR INVITE ---
    @GetMapping("/{id}/add-member")
    public String searchMemberForSpace(@PathVariable Long id,
            @RequestParam String q,
            Model model,
            HttpSession session) {
        Long loggedInId = (Long) session.getAttribute("loggedInArtistId");
        if (loggedInId == null)
            return "redirect:/artists/login";

        Space space = spaceRepository.findById(id).orElseThrow();
        Artist loggedInArtist = artistRepository.findById(loggedInId).orElseThrow();

        model.addAttribute("foundArtists", artistRepository.findByArtistNameContainingIgnoreCase(q));
        model.addAttribute("space", space);
        model.addAttribute("messages", messageRepository.findBySpaceIdOrderBySentAtAsc(id));
        model.addAttribute("currentUser", loggedInArtist);
        model.addAttribute("hasUnread", hasUnreadMessages(loggedInId));

        return "space_detail";
    }

    // --- ADD MEMBER EXEC ---
    @PostMapping("/{id}/add-member-exec")
    public String addMemberToSpaceExec(@PathVariable Long id, @RequestParam Long artistId) {
        Space space = spaceRepository.findById(id).orElseThrow();
        Artist newMember = artistRepository.findById(artistId).orElseThrow();

        space.addMember(newMember);
        spaceRepository.save(space);

        return "redirect:/space/" + id;
    }

    // --- LEAVE / DYNAMIC DELETE ---
    @PostMapping("/{id}/leave")
    public String leaveSpace(@PathVariable Long id, HttpSession session) {
        Long loggedInId = (Long) session.getAttribute("loggedInArtistId");
        if (loggedInId == null)
            return "redirect:/artists/login";

        Space space = spaceRepository.findById(id).orElseThrow();
        Artist loggedInArtist = artistRepository.findById(loggedInId).orElseThrow();

        space.getMembers().remove(loggedInArtist);

        if (space.getMembers().isEmpty()) {
            spaceRepository.delete(space);
        } else {
            spaceRepository.save(space);
        }

        return "redirect:/space";
    }

    // --- REMOVE MEMBER ---
    @PostMapping("/{id}/remove-member")
    public String removeMemberFromSpace(@PathVariable Long id, @RequestParam Long artistId) {
        Space space = spaceRepository.findById(id).orElseThrow();
        Artist artistToRemove = artistRepository.findById(artistId).orElseThrow();

        space.getMembers().remove(artistToRemove);

        if (space.getMembers().isEmpty()) {
            spaceRepository.delete(space);
            return "redirect:/space";
        }

        spaceRepository.save(space);
        return "redirect:/space/" + id;
    }

    // --- HILFSMETHODEN ---

    private boolean hasUnreadMessages(Long artistId) {
        List<Space> mySpaces = spaceRepository.findByMembers_Id(artistId);
        Artist me = artistRepository.findById(artistId).orElseThrow();
        LocalDateTime lastCheck = me.getLastActivityCheck();

        if (lastCheck == null)
            return true; // Falls noch nie eingeloggt, alles als neu markieren

        for (Space s : mySpaces) {
            if (messageRepository.existsBySpaceIdAndSentAtAfter(s.getId(), lastCheck)) {
                return true;
            }
        }
        return false;
    }
}