package org.example.ExternalDevices;

import org.example.Entities.Song;

public class BluetoothDevice {
    public void playBluetooth(Song song)
    {
        System.out.println("Playing song " + song.getName() + " on Bluetooth");
    }
}
