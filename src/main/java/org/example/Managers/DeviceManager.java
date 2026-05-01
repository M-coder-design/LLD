package org.example.Managers;

import org.example.Adapter.BluetoothAdapter;
import org.example.Adapter.EarbudsAdapter;
import org.example.Adapter.IAdapterDevice;
import org.example.Entities.Song;
import org.example.Enums.DEVICES;
import org.example.Factories.DeviceFactory;

public class DeviceManager {
    IAdapterDevice adapterDevice;
    DeviceFactory deviceFactory;
    DEVICES currentDevice;
    public DeviceManager(DeviceFactory deviceFactory)
    {
        this.deviceFactory = deviceFactory;
    }
    public void connectDevice(DEVICES device)
    {
        adapterDevice = deviceFactory.createDevice(device);
        currentDevice = device;
    }
    public void disconnectDevice()
    {
        System.out.println("Disconnecting from device " + currentDevice.toString());
        currentDevice = DEVICES.NONE;
        adapterDevice = null;
    }
    public void playSong(Song s)
    {
        if(adapterDevice!=null)
            adapterDevice.playSong(s);
        else{
            System.out.println("Playing " + s.getName() + " locally");
        }
    }

    public DEVICES getCurrentDevice() {
        return currentDevice;
    }
}
