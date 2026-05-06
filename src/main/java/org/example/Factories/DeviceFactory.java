package org.example.Factories;

import org.example.Adapers.BluetoothAdapter;
import org.example.Adapers.IAdapter;
import org.example.Adapers.WiredDeviceAdapter;
import org.example.Enums.DeviceType;

public class DeviceFactory {
    public static IAdapter returnDevice(DeviceType deviceType)
    {
        switch (deviceType)
        {
            case WIRED_DEVICE -> {
                return new WiredDeviceAdapter();
            }
            case BLUETOOTH -> {
            return new BluetoothAdapter();
        }
            default -> {
            return null;
        }
        }
    }
}
