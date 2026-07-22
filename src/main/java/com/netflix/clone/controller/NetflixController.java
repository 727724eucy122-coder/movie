package com.netflix.clone.controller;

import com.netflix.clone.model.MediaItem;
import com.netflix.clone.service.CatalogService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class NetflixController {

    private final CatalogService catalogService;

    public NetflixController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("video", catalogService.getSingleVideo());
        model.addAttribute("s3VideoUrl", CatalogService.S3_VIDEO_URL);
        return "index";
    }

    @GetMapping("/api/video")
    @ResponseBody
    public MediaItem getVideoApi() {
        return catalogService.getSingleVideo();
    }
}
