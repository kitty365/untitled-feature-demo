package ch.zhaw.untitled_feature.controller;

import java.util.HashSet;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import ch.zhaw.untitled_feature.model.Artist;
import ch.zhaw.untitled_feature.model.Post;
import ch.zhaw.untitled_feature.repository.ArtistRepository;
import ch.zhaw.untitled_feature.repository.GenreRepository;
import ch.zhaw.untitled_feature.repository.PostRepository;
import ch.zhaw.untitled_feature.security.PasswordUtil;
import ch.zhaw.untitled_feature.service.ArtistService;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/artists")
public class ArtistController {

    @Autowired
    private ArtistRepository artistRepository;

    @Autowired
    private ArtistService artistService;

    @Autowired
    private GenreRepository genreRepository;

    @Autowired
    private PostRepository postRepository;

    // --- REGISTRIERUNG ---

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("artist", new Artist());
        model.addAttribute("allGenres", genreRepository.findAll());
        return "register";
    }

    @PostMapping("/register")
    public String processRegistration(
            @ModelAttribute Artist artist,
            @RequestParam String password,
            @RequestParam(required = false) List<Long> genreIds,
            HttpSession session,
            Model model) {
        
        if (artistRepository.findByArtistName(artist.getArtistName()).isPresent()) {
            model.addAttribute("error", "Dieser Künstlername ist bereits vergeben!");
            model.addAttribute("allGenres", genreRepository.findAll());
            return "register";
        }

        artist.setPasswordHash(PasswordUtil.hash(password));

        if (genreIds != null) {
            artist.setGenres(new HashSet<>(genreRepository.findAllById(genreIds)));
        }

        Artist saved = artistRepository.save(artist);
        session.setAttribute("loggedInArtistId", saved.getId());
        session.setAttribute("loggedInArtistIsAdmin", saved.isAdmin());

        return "redirect:/artists/" + saved.getId();
    }

    // --- LISTE & SEARCH ---

    @GetMapping
    public String showArtists(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) String genre,
            Model model) {
        List<Artist> artists;
        boolean hasQ = (q != null && !q.isBlank());
        boolean hasGenre = (genre != null && !genre.isBlank());

        if (hasGenre) {
            artists = artistRepository.findByGenres_Name(genre);
        } else if (hasQ) {
            artists = artistRepository.findByArtistNameContainingIgnoreCase(q);
        } else {
            artists = artistRepository.findAll();
        }

        model.addAttribute("artists", artists);
        model.addAttribute("q", q);
        model.addAttribute("genre", genre);
        return "artists";
    }

    // --- PROFIL (Vereinte Logik: Geo + Empfehlungen) ---

    @GetMapping("/{id}")
    public String showArtistProfile(
            @PathVariable Long id, 
            @RequestParam(required = false) Double lat, 
            @RequestParam(required = false) Double lon, 
            Model model) {
        
        Artist artist = artistRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Artist nicht gefunden: " + id));

        // 1. Posts laden
        List<Post> artistPosts = postRepository.findByArtistIdOrderByCreatedAtDesc(id);

        // 2. Ähnliche Künstler laden (Empfehlungs-Algorithmus)
        List<Artist> similarArtists = artistService.getSimilarArtists(id);

        // 3. Modell befüllen
        model.addAttribute("artist", artist);
        model.addAttribute("posts", artistPosts);
        model.addAttribute("similarArtists", similarArtists);
        
        // 4. Geo-Daten hinzufügen (falls vorhanden für die Karte)
        if (lat != null && lon != null) {
            model.addAttribute("userLat", lat);
            model.addAttribute("userLon", lon);
        }
        
        return "artist_profile"; 
    }

    // --- EDIT ---

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, HttpSession session, Model model) {
        Long loggedInId = (Long) session.getAttribute("loggedInArtistId");

        if (loggedInId == null || !loggedInId.equals(id)) {
            return "redirect:/artists/" + id;
        }

        Artist artist = artistRepository.findById(id).orElseThrow();
        model.addAttribute("artist", artist);
        model.addAttribute("allGenres", genreRepository.findAll());
        return "edit_artist";
    }

    @PostMapping("/edit/{id}")
    public String updateArtist(
            @PathVariable Long id,
            @ModelAttribute Artist artistDetails,
            @RequestParam(required = false) List<Long> genreIds,
            HttpSession session) {
        Long loggedInId = (Long) session.getAttribute("loggedInArtistId");

        if (loggedInId == null || !loggedInId.equals(id)) {
            return "redirect:/artists/" + id;
        }

        Artist existingArtist = artistRepository.findById(id).orElseThrow();
        existingArtist.setArtistName(artistDetails.getArtistName());
        existingArtist.setBio(artistDetails.getBio());
        existingArtist.setProfilePictureUrl(artistDetails.getProfilePictureUrl());

        if (genreIds != null) {
            existingArtist.setGenres(new HashSet<>(genreRepository.findAllById(genreIds)));
        }

        artistRepository.save(existingArtist);
        return "redirect:/artists/" + id;
    }

    // --- LOGIN / LOGOUT ---

    @GetMapping("/login")
    public String showLoginForm() {
        return "login";
    }

    @PostMapping("/login")
    public String processLogin(
            @RequestParam String email,
            @RequestParam String password,
            HttpSession session,
            Model model) {
        Artist artist = artistRepository.findByEmail(email).orElse(null);

        if (artist != null && PasswordUtil.matches(password, artist.getPasswordHash())) {
            session.setAttribute("loggedInArtistId", artist.getId());
            session.setAttribute("loggedInArtistIsAdmin", artist.isAdmin());

            if (artist.isAdmin()) {
                return "redirect:/admin";
            }
            return "redirect:/artists/" + artist.getId();
        } else {
            model.addAttribute("error", "E-Mail oder Passwort falsch");
            return "login";
        }
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}