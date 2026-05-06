package org.example;

import org.example.Entities.Playlist;
import org.example.Enums.DeviceType;
import org.example.Enums.PlaylistStrategy;
import org.example.Facade.SpotifyFacade;
import org.example.Managers.PlaylistManager;

import java.util.List;

public class Main {
    public static void main(String[] args) {


        SpotifyFacade spotifyFacade = new SpotifyFacade();
        spotifyFacade.generate();
        spotifyFacade.playPlayList(DeviceType.WIRED_DEVICE,"Playlist_1");
        spotifyFacade.resumePlaylist();
    }
}