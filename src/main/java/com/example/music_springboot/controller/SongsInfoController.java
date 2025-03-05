package com.example.music_springboot.controller;


import com.example.music_springboot.Service.SongsInfoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/hive")
public class SongsInfoController {
    private final SongsInfoService songsInfoService;

    public SongsInfoController(SongsInfoService songsInfoService) {
        this.songsInfoService = songsInfoService;
    }

    @GetMapping("/songs")
    public List<Map<String, Object>> getSongs() {
        return songsInfoService.getAllSongs();

    }
}
