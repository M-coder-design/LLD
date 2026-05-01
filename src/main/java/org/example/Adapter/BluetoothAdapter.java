package org.example.Adapter;

import org.example.Entities.Song;
import org.example.ExternalDevices.BluetoothDevice;

public class BluetoothAdapter implements IAdapterDevice{
    BluetoothDevice bluetoothDevice;
    public BluetoothAdapter()
    {
        bluetoothDevice = new BluetoothDevice();
        System.out.println("Connected to Bluetooth device");
    }
    @Override
    public void playSong(Song song) {
        bluetoothDevice.playBluetooth(song);
    }
}
