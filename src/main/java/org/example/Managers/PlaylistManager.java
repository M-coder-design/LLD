package org.example.Managers;

import org.example.Entities.Playlist;
import org.example.Enums.PlaylistStrategy;
import org.example.Strategy.CustomPlaylist;
import org.example.Strategy.IPlaylistStrategy;
import org.example.Strategy.RandomPlaylist;
import org.example.Strategy.SequentialPlaylist;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class PlaylistManager {
    private Map<Playlist, IPlaylistStrategy> playlists;
    private Playlist currentPlaylist;
    private DeviceManager deviceManager;
    public PlaylistManager(DeviceManager deviceManager)
    {
        playlists = new HashMap<>();
        this.deviceManager = deviceManager;
    }
    public void addPlayList(Playlist playlist, PlaylistStrategy strategy)
    {
        switch (strategy)
        {
            case PlaylistStrategy.CUSTOM:
                playlists.put(playlist,new CustomPlaylist());
                break;
            case PlaylistStrategy.RANDOM:
                playlists.put(playlist,new RandomPlaylist());
                break;
            case PlaylistStrategy.SEQUENTIAL:
                playlists.put(playlist,new SequentialPlaylist());
                break;
            default:
                return;
        }
    }

    public Map<Playlist, IPlaylistStrategy> getPlaylists() {
        return playlists;
    }

    public Playlist getCurrentPlaylist() {
        return currentPlaylist;
    }

    public void setCurrentPlaylist(Playlist currentPlaylist) {
        if(playlists.keySet().stream().anyMatch(playlist -> playlist.equals(currentPlaylist)))
        {
            System.out.println("Setting current Playlist to " + currentPlaylist.getName());
            this.currentPlaylist = currentPlaylist;
            return;
        }
    }

    public void playCurrentPlaylist()
    {
        IPlaylistStrategy strategy = playlists.get(this.currentPlaylist);
        strategy.startPlayList(this.currentPlaylist, deviceManager);
    }

    public Playlist getPlayList(String name)
    {
        if(!playlists.keySet().stream().anyMatch(playlist -> playlist.getName().equals(name)))
        {
            System.out.println("No playlist with name: " + name);
            return null;
        }
        return playlists.keySet().stream().filter(playlist -> playlist.getName().equals(name)).findFirst().get();
    }

    public void pausePlaylist()
    {
        currentPlaylist.setPaused(true);
    }
    public void resumePlaylist()
    {
        currentPlaylist.setPaused(false);
        playCurrentPlaylist();
    }
}
