package org.example.Strategy;

import org.example.Entities.Playlist;
import org.example.Entities.Song;
import org.example.Managers.DeviceManager;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Random;

public class CustomPlaylist extends IPlaylistStrategy{
    @Override
    public void startPlayList(Playlist playlist, DeviceManager manager) {
        try{
            Song currentSong = playlist.getCurrentSong();
            if(currentSong!=null)
            {
                System.out.println("Playing song " + playlist.getCurrentSong().getSongName() + " from playlist " + playlist.getName());
                playCurrentSong(manager, playlist);
                playlist.setCurrentSong(null);
                playlist.setCurrentDuration(0.0);
                if(playlist.isPaused())
                {
                    return;
                }
            }
            int currentSize = playlist.getSongs().size() - 1;
            while(currentSize > 0)
            {
                System.out.println("Enter a number between 0 to " + currentSize);
                BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
                int num = Integer.parseInt(br.readLine());
                while(num<0 || num>=currentSize)
                {
                    System.out.println("Enter a number between 0 to " + currentSize);
                    num = Integer.parseInt(br.readLine());
                }
                Song song = playlist.getSongs().get(num);
                System.out.println("Starting song: " + song.getSongName() + " from playlist: " + playlist.getName());
                playlist.setCurrentSong(song);
                playlist.setCurrentDuration(song.getDuration());
                playlist.removeSong(song);
                playCurrentSong(manager,playlist);
                currentSize--;
                if(playlist.isPaused())
                {
                    return;
                }
            }
        } catch (IOException ex)
        {
            System.out.println("Exception : " + ex.getMessage());
        }
    }
}
