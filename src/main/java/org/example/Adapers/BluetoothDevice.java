package org.example.Adapers;

import org.example.Entities.Song;

public class BluetoothDevice {
    public void playBluetooth(Song s)
    {
        System.out.printf("Playing song : %s on bluetooth device%n",s.getSongName());
    }
}
