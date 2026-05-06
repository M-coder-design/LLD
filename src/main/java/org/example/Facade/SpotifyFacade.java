package org.example.Facade;

import org.example.Entities.Playlist;
import org.example.Enums.DeviceType;
import org.example.Enums.PlaylistStrategy;
import org.example.Managers.DeviceManager;
import org.example.Managers.PlaylistManager;
import org.example.PlaylistGenerator;

import java.util.List;

public class SpotifyFacade {
    private DeviceManager deviceManager;
    private PlaylistManager playlistManager;
    public SpotifyFacade()
    {
        this.deviceManager = new DeviceManager();
        this.playlistManager = new PlaylistManager(deviceManager);
    }

    public void generate()
    {
        List<Playlist> playList =  PlaylistGenerator.generate();
        for(Playlist playlist: playList)
        {
            playlistManager.addPlayList(playlist, PlaylistStrategy.SEQUENTIAL);
        }
    }
    public void playPlayList(DeviceType deviceType, String name)
    {
        Playlist playlist = playlistManager.getPlayList(name);
        if(playlist == null)
            return;
        deviceManager.connectDevice(deviceType);
        playlistManager.setCurrentPlaylist(playlist);
        playlistManager.playCurrentPlaylist();
    }

    public void pausePlaylist()
    {
        playlistManager.pausePlaylist();
    }
    public void resumePlaylist()
    {
        playlistManager.resumePlaylist();
    }
}
