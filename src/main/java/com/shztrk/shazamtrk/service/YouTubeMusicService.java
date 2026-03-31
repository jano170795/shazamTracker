package com.shztrk.shazamtrk.service;

import com.google.api.services.youtube.YouTube;
import com.google.api.services.youtube.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Collections;


@Service
public class YouTubeMusicService {

    @Autowired
    private YouTube youtubeService; // El bean que configuramos en YouTubeConfig

    public String addSongToPlaylist(String artist, String title, String playlistId) throws IOException, IOException {
        // 1. Buscar el video
        String query = artist + " " + title;
        YouTube.Search.List search = youtubeService.search().list(Collections.singletonList("id"));
        search.setQ(query);
        search.setType(Collections.singletonList("video"));
        search.setVideoCategoryId("10"); // Categoría Música
        search.setMaxResults(1L);

        SearchListResponse searchResponse = search.execute();
        if (searchResponse.getItems().isEmpty()) {
            return "No se encontró la canción";
        }

        String videoId = searchResponse.getItems().get(0).getId().getVideoId();

        // 2. Insertar en Playlist
        PlaylistItem item = new PlaylistItem();
            PlaylistItemSnippet snippet = new PlaylistItemSnippet();
        snippet.setPlaylistId(findPlaylistIdByName(playlistId));

        ResourceId resourceId = new ResourceId();
        resourceId.setKind("youtube#video");
        resourceId.setVideoId(videoId);
        snippet.setResourceId(resourceId);



        item.setSnippet(snippet);
        youtubeService.playlistItems()
                .insert(Collections.singletonList("snippet"), item)
                .execute();

        return "Añadida con éxito! ID: " + videoId;
    }
    public String findPlaylistIdByName(String playlistName) throws IOException {
        // Pedimos a YouTube la lista de nuestras playlists
        YouTube.Playlists.List request = youtubeService.playlists()
                .list(Collections.singletonList("snippet"))
                .setMine(true)
                .setMaxResults(50L);

        PlaylistListResponse response = request.execute();

        // Buscamos la que coincida con el nombre que enviaste
        for (Playlist playlist : response.getItems()) {
            if (playlist.getSnippet().getTitle().equalsIgnoreCase(playlistName)) {
                return playlist.getId(); // Devolvemos el ID alfanumérico
            }
        }
        return null; // No se encontró ninguna con ese nombre
    }
}