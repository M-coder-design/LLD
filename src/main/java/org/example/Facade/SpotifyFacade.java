package org.example.Facade;

import org.example.Factories.DeviceFactory;
import org.example.Managers.DeviceManager;
import org.example.Managers.PlaylistManager;

public class SpotifyFacade {
    private DeviceManager deviceManager;
    private PlaylistManager playlistManager;
    public SpotifyFacade()
    {
        deviceManager = new DeviceManager(new DeviceFactory());
        playlistManager = new PlaylistManager();
    }
    public createPlaylist
}
