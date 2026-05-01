package org.example.Strategies;

import org.example.Entities.Playlist;
import org.example.Entities.Song;

import java.util.List;
import java.util.Objects;

public class SequentialStrategy implements IPlaylistStrategy{
    @Override
    public void playlist(Playlist playlist) {
        if(!Objects.isNull(playlist.getCurrentSong()))
        {
            playlist.playCurrentSong();
        }
        playlist.getNext().stream().forEach(
                playlist::play
        );
    }
}
