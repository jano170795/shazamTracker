package com.shztrk.shazamtrk.controller;


import com.shztrk.shazamtrk.model.ShazamRequest;
import com.shztrk.shazamtrk.service.YouTubeMusicService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/webhook")

public class WebhookController {
    private final YouTubeMusicService musicService;

    public WebhookController(YouTubeMusicService musicService) {
        this.musicService = musicService;
    }

    @PostMapping("/shazam")
    public ResponseEntity<String> handleShazam(@RequestBody ShazamRequest request) {

        String playlistId = "SHAZAMEADOS";
        if (musicService == null) {
            return ResponseEntity.status(500).body("Error: El servicio de música no se cargó.");
        }

        try {
            //System.out.println("Nueva canción capturada: " + request.getTrackTitle() + " de " + request.getArtist());
            // Reemplaza esto con el ID de tu playlist de YouTube Music

            String result = musicService.addSongToPlaylist(
                    request.getArtist(),
                    request.getTrackTitle(),
                    playlistId
            );

            return ResponseEntity.ok(result);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Error: " + e.getMessage());
        }

    }
}
