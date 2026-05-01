package org.example.Adapter;

import org.example.Entities.Song;
import org.example.ExternalDevices.Earbuds;

public class EarbudsAdapter implements IAdapterDevice{
    Earbuds earbuds;
    public EarbudsAdapter()
    {
        earbuds = new Earbuds();
        System.out.println("Connected to Earbuds device");
    }
    @Override
    public void playSong(Song song) {
        earbuds.playEarbuds(song);
    }
}
