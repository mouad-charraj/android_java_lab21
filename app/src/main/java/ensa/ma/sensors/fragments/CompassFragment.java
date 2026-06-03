package ensa.ma.sensors.fragments;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.Locale;

public class CompassFragment extends Fragment implements SensorEventListener {

    private SensorManager sensorManager_mouad;
    private Sensor accelerometer_mouad;
    private Sensor magnetometer_mouad;

    private TextView textView_mouad;

    private final float[] gravityValues_mouad = new float[3];
    private final float[] magneticValues_mouad = new float[3];

    private boolean hasGravity_mouad = false;
    private boolean hasMagnetic_mouad = false;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater_mouad,
            @Nullable ViewGroup parent_mouad,
            @Nullable Bundle savedInstanceState_mouad) {

        LinearLayout layout_mouad = new LinearLayout(requireContext());
        layout_mouad.setOrientation(LinearLayout.VERTICAL);
        layout_mouad.setPadding(24, 24, 24, 24);

        textView_mouad = new TextView(requireContext());
        textView_mouad.setTextSize(22);
        textView_mouad.setTextColor(0xFFD81B60); // Accent color

        TextView footer_mouad = new TextView(requireContext());
        footer_mouad.setText("\nRealise par CHARRAJ Mouad aka ZERO-XR7");
        footer_mouad.setTextSize(12);

        layout_mouad.addView(textView_mouad);
        layout_mouad.addView(footer_mouad);

        sensorManager_mouad = (SensorManager)
                requireActivity().getSystemService(Context.SENSOR_SERVICE);

        accelerometer_mouad =
                sensorManager_mouad.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);

        magnetometer_mouad =
                sensorManager_mouad.getDefaultSensor(Sensor.TYPE_MAGNETIC_FIELD);

        return layout_mouad;
    }

    @Override
    public void onResume() {
        super.onResume();

        if (accelerometer_mouad != null) {
            sensorManager_mouad.registerListener(
                    this,
                    accelerometer_mouad,
                    SensorManager.SENSOR_DELAY_UI);
        }

        if (magnetometer_mouad != null) {
            sensorManager_mouad.registerListener(
                    this,
                    magnetometer_mouad,
                    SensorManager.SENSOR_DELAY_UI);
        }

        if (accelerometer_mouad == null || magnetometer_mouad == null) {
            textView_mouad.setText("Boussole indisponible (Mouad) : capteur manquant.");
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        sensorManager_mouad.unregisterListener(this);
    }

    @Override
    public void onSensorChanged(SensorEvent event_mouad) {

        if (event_mouad.sensor.getType() == Sensor.TYPE_ACCELEROMETER) {
            System.arraycopy(event_mouad.values, 0, gravityValues_mouad, 0, 3);
            hasGravity_mouad = true;
        }

        if (event_mouad.sensor.getType() == Sensor.TYPE_MAGNETIC_FIELD) {
            System.arraycopy(event_mouad.values, 0, magneticValues_mouad, 0, 3);
            hasMagnetic_mouad = true;
        }

        if (hasGravity_mouad && hasMagnetic_mouad) {
            float[] rotationMatrix_mouad = new float[9];
            float[] orientation_mouad = new float[3];

            boolean success_mouad = SensorManager.getRotationMatrix(
                    rotationMatrix_mouad,
                    null,
                    gravityValues_mouad,
                    magneticValues_mouad);

            if (success_mouad) {
                SensorManager.getOrientation(rotationMatrix_mouad, orientation_mouad);

                float azimuthRadians_mouad = orientation_mouad[0];
                float azimuthDegrees_mouad =
                        (float) Math.toDegrees(azimuthRadians_mouad);

                if (azimuthDegrees_mouad < 0) {
                    azimuthDegrees_mouad += 360;
                }

                textView_mouad.setText(String.format(Locale.US,
                        "Direction (Mouad) : %.1f°\n%s",
                        azimuthDegrees_mouad, getDirectionName_mouad(azimuthDegrees_mouad)));
            }
        }
    }

    private String getDirectionName_mouad(float degree_mouad) {
        if (degree_mouad >= 337.5 || degree_mouad < 22.5) {
            return "Nord";
        } else if (degree_mouad < 67.5) {
            return "Nord-Est";
        } else if (degree_mouad < 112.5) {
            return "Est";
        } else if (degree_mouad < 157.5) {
            return "Sud-Est";
        } else if (degree_mouad < 202.5) {
            return "Sud";
        } else if (degree_mouad < 247.5) {
            return "Sud-Ouest";
        } else if (degree_mouad < 292.5) {
            return "Ouest";
        } else {
            return "Nord-Ouest";
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor_mouad, int accuracy_mouad) {
    }
}
