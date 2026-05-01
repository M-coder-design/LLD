package org.example.Factories;

import org.example.Adapter.BluetoothAdapter;
import org.example.Adapter.EarbudsAdapter;
import org.example.Adapter.IAdapterDevice;
import org.example.Enums.DEVICES;

public class DeviceFactory {
    public IAdapterDevice createDevice(DEVICES device)
    {
        return switch (device) {
            case BLUETOOTH -> new BluetoothAdapter();
            case EARBUDS -> new EarbudsAdapter();
            default -> null;
        };
    }
}
