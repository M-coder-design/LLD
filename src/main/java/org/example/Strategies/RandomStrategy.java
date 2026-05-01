package org.example.Strategies;

import org.example.Entities.Playlist;
import org.example.Entities.Song;

import java.util.List;
import java.util.Objects;
import java.util.Random;

public class RandomStrategy implements IPlaylistStrategy{
    @Override
    public void playlist(Playlist playlist) {
        if(!Objects.isNull(playlist.getCurrentSong()))
        {
            playlist.playCurrentSong();
        }
        List<Song> songPlaylist = playlist.getNext().stream().toList();
        int size = songPlaylist.size();
        while(size>0)
        {
            Random rand = new Random();
            int randNum = rand.nextInt(size);
            playlist.play(songPlaylist.get(randNum));
            size = songPlaylist.size();
        }
    }
}
