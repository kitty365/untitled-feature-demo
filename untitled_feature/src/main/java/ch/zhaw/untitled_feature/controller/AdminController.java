package ch.zhaw.untitled_feature.controller;

import ch.zhaw.untitled_feature.model.Message;
import ch.zhaw.untitled_feature.model.Space;
import ch.zhaw.untitled_feature.repository.ArtistRepository;
import ch.zhaw.untitled_feature.repository.MessageRepository;
import ch.zhaw.untitled_feature.repository.PostRepository;
import ch.zhaw.untitled_feature.repository.SpaceRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private ArtistRepository artistRepository;

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private SpaceRepository spaceRepository;

    @Autowired
    private MessageRepository messageRepository;

    private boolean requireAdmin(HttpSession session) {
        Boolean isAdmin = (Boolean) session.getAttribute("loggedInArtistIsAdmin");
        return Boolean.TRUE.equals(isAdmin);
    }

    @GetMapping
    public String dashboard(HttpSession session, Model model) {
        if (!requireAdmin(session)) return "redirect:/artists/login";

        model.addAttribute("allArtists", artistRepository.findAll());
        return "admin_dashboard";
    }

    @PostMapping("/users/{id}/delete")
    public String deleteUser(@PathVariable Long id, HttpSession session) {
        if (!requireAdmin(session)) return "redirect:/artists/login";

        Long me = (Long) session.getAttribute("loggedInArtistId");
        if (me != null && me.equals(id)) {
            return "redirect:/admin?error=self-delete";
        }

        // 1. Alle Posts des Users löschen
        artistRepository.findById(id).ifPresent(artist -> {
            postRepository.deleteAll(postRepository.findByArtistIdOrderByCreatedAtDesc(id));
        });

        // 2. User aus allen Spaces entfernen (Messages und MP3s bleiben)
        List<Space> spaces = spaceRepository.findByMembers_Id(id);
        artistRepository.findById(id).ifPresent(artist -> {
            for (Space space : spaces) {
                space.getMembers().remove(artist);
                spaceRepository.save(space);
            }
        });

        // 3. Messages: senderName setzen (falls noch nicht vorhanden) und sender auf null setzen
        artistRepository.findById(id).ifPresent(artist -> {
            List<Message> messages = messageRepository.findBySenderId(id);
            for (Message message : messages) {
                // Name speichern falls noch nicht gesetzt
                if (message.getSenderName() == null) {
                    message.setSenderName(artist.getArtistName());
                }
                message.setSender(null);
                messageRepository.save(message);
            }
        });

        // 4. User löschen
        artistRepository.deleteById(id);
        return "redirect:/admin";
    }
}
