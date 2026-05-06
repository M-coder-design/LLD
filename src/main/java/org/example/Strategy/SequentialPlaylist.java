package org.example.Strategy;

import org.example.Entities.Playlist;
import org.example.Entities.Song;
import org.example.Managers.DeviceManager;

import java.util.Iterator;

public class SequentialPlaylist extends IPlaylistStrategy{
    @Override
    public void startPlayList(Playlist playlist, DeviceManager manager) {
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
//            for(Song song: playlist.getSongs())
//            {
//                System.out.println("Starting song: " + song.getSongName() + "from playlist: " + playlist.getName());
//                playlist.setCurrentSong(song);
//                playlist.setCurrentDuration(song.getDuration());
//                playlist.removeSong(song);
//                playCurrentSong(manager,playlist);
//                if(playlist.isPaused())
//                {
//                    return;
//                }
//            }
            Iterator<Song> it = playlist.getSongs().iterator();
            int index = 0;
            while(it.hasNext())
            {
                Song song = it.next();
                System.out.println("Starting song: " + song.getSongName() + " from playlist: " + playlist.getName());
                playlist.setCurrentSong(song);
                playlist.setCurrentDuration(song.getDuration());
                it.remove();
                index++;
                if(index%2==0)
                    playlist.setPaused(true);
                playCurrentSong(manager, playlist);
                if(playlist.isPaused())
                {
                    return;
                }
            }
    }
}
