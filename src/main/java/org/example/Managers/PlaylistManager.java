package org.example.Managers;

import org.example.Entities.Playlist;
import org.example.Strategies.IPlaylistStrategy;

import java.util.HashMap;
import java.util.Map;

public class PlaylistManager {
    private Map<Playlist, IPlaylistStrategy> playlistRecord;
    private Playlist currentPlaylist;
    public PlaylistManager()
    {
        playlistRecord = new HashMap<>();
    }
    public void addPlayList(Playlist playlist, IPlaylistStrategy playlistStrategy)
    {
        playlistRecord.put(playlist,playlistStrategy);
        System.out.println("Added playlist " + playlist);
    }
}
