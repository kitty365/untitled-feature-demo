package ch.zhaw.untitled_feature;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import ch.zhaw.untitled_feature.service.FileService;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    private FileService fileService;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Macht den lokalen Ordner unter der URL /uploads/** erreichbar
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:" + fileService.getUploadDir());
    }
}