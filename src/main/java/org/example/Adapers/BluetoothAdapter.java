package org.example.Adapers;

import org.example.Entities.Song;

public class BluetoothAdapter implements IAdapter{
    private BluetoothDevice device;
    public BluetoothAdapter()
    {
        this.device = new BluetoothDevice();
    }
    @Override
    public void playSong(Song song) {
        device.playBluetooth(song);
    }
}
