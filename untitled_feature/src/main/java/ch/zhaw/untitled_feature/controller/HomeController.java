package ch.zhaw.untitled_feature.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import ch.zhaw.untitled_feature.service.GeniusService;

@Controller
public class HomeController {

    @Autowired
    private GeniusService geniusService;

    /**
     * Startseite: Holt das Producer-Spotlight DTO und übergibt es an das Template.
     */
   @GetMapping("/")
public String index(Model model) {
    // Wir nennen das Attribut jetzt songBio statt vibe
    model.addAttribute("songBio", geniusService.getRandomInspiration());
    return "index";
}
}