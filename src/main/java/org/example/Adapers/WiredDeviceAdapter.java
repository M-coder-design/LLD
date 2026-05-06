package org.example.Adapers;

import org.example.Entities.Song;

public class WiredDeviceAdapter implements IAdapter{
    private WiredDevice wiredDevice;
    public WiredDeviceAdapter()
    {
        this.wiredDevice = new WiredDevice();
    }
    @Override
    public void playSong(Song song) {
        wiredDevice.playWiredDevice(song);
    }
}
