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

import java.util.LinkedList;
import java.util.Queue;

public class ActivityRecognitionFragment extends Fragment
        implements SensorEventListener {

    private SensorManager sensorManager_mouad;
    private Sensor accelerometer_mouad;

    private TextView resultView_mouad;

    private final float[] gravity_mouad = new float[3];
    private final Queue<Float> movementWindow_mouad = new LinkedList<>();

    private static final int WINDOW_SIZE_MOUAD = 30;
    private static final float ALPHA_MOUAD = 0.8f;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater_mouad,
            @Nullable ViewGroup parent_mouad,
            @Nullable Bundle savedInstanceState_mouad) {

        LinearLayout layout_mouad = new LinearLayout(requireContext());
        layout_mouad.setOrientation(LinearLayout.VERTICAL);
        layout_mouad.setPadding(24, 24, 24, 24);

        resultView_mouad = new TextView(requireContext());
        resultView_mouad.setTextSize(22);
        resultView_mouad.setTextColor(0xFF1976D2); // Material Blue

        TextView footer_mouad = new TextView(requireContext());
        footer_mouad.setText("\nRealise par CHARRAJ Mouad aka ZERO-XR7");
        footer_mouad.setTextSize(12);

        layout_mouad.addView(resultView_mouad);
        layout_mouad.addView(footer_mouad);

        sensorManager_mouad = (SensorManager)
                requireActivity().getSystemService(Context.SENSOR_SERVICE);

        accelerometer_mouad =
                sensorManager_mouad.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);

        return layout_mouad;
    }

    @Override
    public void onResume() {
        super.onResume();

        if (accelerometer_mouad != null) {
            sensorManager_mouad.registerListener(
                    this,
                    accelerometer_mouad,
                    SensorManager.SENSOR_DELAY_GAME);
        } else {
            resultView_mouad.setText("Accéléromètre indisponible (Mouad).");
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        sensorManager_mouad.unregisterListener(this);
    }

    @Override
    public void onSensorChanged(SensorEvent event_mouad) {

        float x_mouad = event_mouad.values[0];
        float y_mouad = event_mouad.values[1];
        float z_mouad = event_mouad.values[2];

        gravity_mouad[0] = ALPHA_MOUAD * gravity_mouad[0] + (1 - ALPHA_MOUAD) * x_mouad;
        gravity_mouad[1] = ALPHA_MOUAD * gravity_mouad[1] + (1 - ALPHA_MOUAD) * y_mouad;
        gravity_mouad[2] = ALPHA_MOUAD * gravity_mouad[2] + (1 - ALPHA_MOUAD) * z_mouad;

        float linearX_mouad = x_mouad - gravity_mouad[0];
        float linearY_mouad = y_mouad - gravity_mouad[1];
        float linearZ_mouad = z_mouad - gravity_mouad[2];

        float movement_mouad = (float) Math.sqrt(
                linearX_mouad * linearX_mouad
                        + linearY_mouad * linearY_mouad
                        + linearZ_mouad * linearZ_mouad);

        addMovementValue_mouad(movement_mouad);

        String activity_mouad = classifyActivity_mouad(x_mouad, y_mouad, z_mouad);

        resultView_mouad.setText(
                "X : " + x_mouad + "\n"
                        + "Y : " + y_mouad + "\n"
                        + "Z : " + z_mouad + "\n\n"
                        + "Mouvement (Mouad) : " + movement_mouad + "\n\n"
                        + "Activité détectée : " + activity_mouad);
    }

    private void addMovementValue_mouad(float movement_val_mouad) {
        if (movementWindow_mouad.size() >= WINDOW_SIZE_MOUAD) {
            movementWindow_mouad.poll();
        }

        movementWindow_mouad.add(movement_val_mouad);
    }

    private String classifyActivity_mouad(float x_mouad, float y_mouad, float z_mouad) {

        if (movementWindow_mouad.size() < WINDOW_SIZE_MOUAD) {
            return "Calibration (Mouad)...";
        }

        float mean_mouad = 0f;
        float max_mouad = 0f;

        for (float val_mouad : movementWindow_mouad) {
            mean_mouad += val_mouad;
            max_mouad = Math.max(max_mouad, val_mouad);
        }

        mean_mouad = mean_mouad / movementWindow_mouad.size();

        float variance_mouad = 0f;

        for (float val_mouad : movementWindow_mouad) {
            variance_mouad += (val_mouad - mean_mouad) * (val_mouad - mean_mouad);
        }

        variance_mouad = variance_mouad / movementWindow_mouad.size();

        float standardDeviation_mouad = (float) Math.sqrt(variance_mouad);

        if (max_mouad > 10f) {
            return "Saut (Mouad)";
        }

        if (standardDeviation_mouad > 1.2f) {
            return "Marche (Mouad)";
        }

        if (Math.abs(z_mouad) > 8f) {
            return "Stable / téléphone à plat";
        }

        if (Math.abs(y_mouad) > 7f || Math.abs(x_mouad) > 7f) {
            return "Assis ou debout (Mouad)";
        }

        return "Position stable";
    }

    @Override
    public void onAccuracyChanged(Sensor sensor_mouad, int accuracy_mouad) {
    }
}
