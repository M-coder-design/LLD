package org.example.Managers;

import org.example.Adapers.IAdapter;
import org.example.Entities.Song;
import org.example.Enums.DeviceType;
import org.example.Factories.DeviceFactory;

public class DeviceManager {
    private DeviceType connectedDevice;
    public DeviceManager()
    {
        connectedDevice = DeviceType.NONE;
    }
    public boolean connectDevice(DeviceType connectedDevice)
    {
        if(connectedDevice.equals(DeviceType.NONE))
            return disconnectDevice();
        this.connectedDevice = connectedDevice;
        System.out.printf("Connected to device: %s%n", connectedDevice.toString());
        return true;
    }
    public boolean disconnectDevice()
    {
        if(connectedDevice.equals(DeviceType.NONE))
        {
            System.out.println("Device is already disconnected");
            return true;
        }
        this.connectedDevice = DeviceType.NONE;
        System.out.println("Successfully disconnected device");
        return true;
    }

    public void playSong(Song s)
    {
        IAdapter deviceAdapter = DeviceFactory.returnDevice(this.connectedDevice);
        if(deviceAdapter!=null)
           deviceAdapter.playSong(s);
        else
            System.out.printf("Song: %s playing in normal mode%n",s.getSongName());
    }
}
