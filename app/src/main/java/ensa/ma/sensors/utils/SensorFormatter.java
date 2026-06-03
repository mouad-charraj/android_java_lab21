package ensa.ma.sensors.utils;

import android.hardware.Sensor;
import android.os.Build;

public class SensorFormatter {

    public static String format(Sensor sensor_mouad) {
        String result_mouad = "Id : " + (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N ? sensor_mouad.getId() : "N/A") + "\n"
                + "Name : " + sensor_mouad.getName() + "\n"
                + "Vendor : " + sensor_mouad.getVendor() + "\n"
                + "Version : " + sensor_mouad.getVersion() + "\n"
                + "Type : " + (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT ? sensor_mouad.getStringType() : "N/A") + "\n"
                + "Int Type : " + sensor_mouad.getType() + "\n"
                + "Resolution : " + sensor_mouad.getResolution() + "\n"
                + "Power : " + sensor_mouad.getPower() + " mA\n"
                + "Maximum Range : " + sensor_mouad.getMaximumRange() + "\n"
                + "Min Delay : " + sensor_mouad.getMinDelay() + " µs\n";
        
        return result_mouad + "\nRealise par CHARRAJ Mouad aka ZERO-XR7";
    }
}
