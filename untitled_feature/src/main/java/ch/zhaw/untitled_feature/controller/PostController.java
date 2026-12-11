package ch.zhaw.untitled_feature.controller;

import ch.zhaw.untitled_feature.model.Post;
import ch.zhaw.untitled_feature.model.Artist;
import ch.zhaw.untitled_feature.repository.PostRepository;
import ch.zhaw.untitled_feature.service.FileService;
import ch.zhaw.untitled_feature.repository.ArtistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import jakarta.servlet.http.HttpSession;
import java.util.List;

@Controller
@RequestMapping("/posts")
public class PostController {
    
    @Autowired
    private PostRepository postRepository;

    @Autowired
    private FileService fileService; 

    @Autowired
    private ArtistRepository artistRepository;
    
    // Alle Posts anzeigen (Feed)
    @GetMapping
    public String getAllPosts(Model model, HttpSession session) {
        Long loggedInArtistId = (Long) session.getAttribute("loggedInArtistId");
        Artist currentUser = null;
        
        if (loggedInArtistId != null) {
            currentUser = artistRepository.findById(loggedInArtistId).orElse(null);
        }
        
        List<Post> posts = postRepository.findAllByOrderByCreatedAtDesc();
        model.addAttribute("posts", posts);
        model.addAttribute("currentUser", currentUser);
        return "posts";
    }
    
    // Neuen Post erstellen
    @PostMapping("/create")
    public String createPost(@RequestParam String title,
                            @RequestParam(required = false) String lyrics,
                            @RequestParam(required = false) MultipartFile mp3File,
                            @RequestParam(required = false) String locationName,
                            @RequestParam(required = false) Double latitude,
                            @RequestParam(required = false) Double longitude,
                            HttpSession session) {
        
        Long loggedInArtistId = (Long) session.getAttribute("loggedInArtistId");
        if (loggedInArtistId == null) return "redirect:/login";
        
        Artist artist = artistRepository.findById(loggedInArtistId).orElse(null);
        if (artist == null) return "redirect:/login";
        
        Post post = new Post();
        post.setArtist(artist);
        post.setTitle(title);
        post.setLyrics(lyrics);
        post.setLocationName(locationName);
        post.setLatitude(latitude);
        post.setLongitude(longitude);
        
        if (mp3File != null && !mp3File.isEmpty()) {
            try {
                String mp3Url = fileService.saveFile(mp3File); 
                post.setMp3Url(mp3Url);
            } catch (Exception e) {
                System.err.println("Upload failed: " + e.getMessage());
            }
        }
        
        postRepository.save(post);
        return "redirect:/posts";
    }

    // Löschen mit dynamischer Weiterleitung
// In PostController.java
@PostMapping("/delete/{id}")
public String deletePost(@PathVariable Long id, 
                         @RequestParam(required = false) String redirectPath, 
                         HttpSession session) {
    
    // Wir holen den User aus der Session (achte darauf, ob dein Attribut "currentUser" oder "loggedInArtistId" heißt)
    // Falls du nur die ID in der Session hast:
    Long loggedInId = (Long) session.getAttribute("loggedInArtistId");
    Post post = postRepository.findById(id).orElse(null);
    
    if (post != null && loggedInId != null && post.getArtist().getId().equals(loggedInId)) {
        postRepository.delete(post);
        System.out.println("Post gelöscht. Redirecting to: " + redirectPath);
    }
    
    // Die Magie: Wenn redirectPath da ist, nutze ihn!
    if (redirectPath != null && !redirectPath.isEmpty()) {
        return "redirect:" + redirectPath;
    }
    
    return "redirect:/posts"; // Fallback zum Feed
}
}