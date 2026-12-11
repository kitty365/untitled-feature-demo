package ch.zhaw.untitled_feature.controller;

import ch.zhaw.untitled_feature.model.Artist;
import ch.zhaw.untitled_feature.model.Space;
import ch.zhaw.untitled_feature.repository.ArtistRepository;
import ch.zhaw.untitled_feature.repository.MessageRepository;
import ch.zhaw.untitled_feature.repository.SpaceRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.time.LocalDateTime;
import java.util.List;

@ControllerAdvice
public class GlobalNavbarAdvice {

    @Autowired
    private SpaceRepository spaceRepository;
    @Autowired
    private ArtistRepository artistRepository;
    @Autowired
    private MessageRepository messageRepository;

    // Diese Methode macht "hasUnread" in ALLEN HTML-Templates verfügbar
    @ModelAttribute("hasUnread")
    public boolean addHasUnreadToModel(HttpSession session) {
        Long loggedInId = (Long) session.getAttribute("loggedInArtistId");
        if (loggedInId == null) return false;

        Artist me = artistRepository.findById(loggedInId).orElse(null);
        if (me == null || me.getLastActivityCheck() == null) return false;

        List<Space> mySpaces = spaceRepository.findByMembers_Id(loggedInId);
        LocalDateTime lastCheck = me.getLastActivityCheck();

        for (Space s : mySpaces) {
            // Prüfen, ob es neue Nachrichten seit dem letzten Check gibt
            if (messageRepository.existsBySpaceIdAndSentAtAfter(s.getId(), lastCheck)) {
                return true;
            }
        }
        return false;
    }
}