package ensa.ma.sensors.fragments;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import java.util.Locale;

public class StepCounterFragment extends Fragment implements SensorEventListener {

    private SensorManager sensorManager_mouad;
    private Sensor stepCounterSensor_mouad;
    private TextView textView_mouad;
    private float initialSteps_mouad = -1;

    private final ActivityResultLauncher<String> permissionLauncher_mouad =
            registerForActivityResult(
                    new ActivityResultContracts.RequestPermission(),
                    isGranted -> {
                        if (isGranted) {
                            startSensor_mouad();
                        } else {
                            textView_mouad.setText("Permission refusée (Mouad).");
                        }
                    });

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
        textView_mouad.setTextColor(0xFF2E7D32); // Dark Green

        TextView footer_mouad = new TextView(requireContext());
        footer_mouad.setText("\nRealise par CHARRAJ Mouad aka ZERO-XR7");
        footer_mouad.setTextSize(12);

        layout_mouad.addView(textView_mouad);
        layout_mouad.addView(footer_mouad);

        sensorManager_mouad = (SensorManager)
                requireActivity().getSystemService(Context.SENSOR_SERVICE);

        stepCounterSensor_mouad =
                sensorManager_mouad.getDefaultSensor(Sensor.TYPE_STEP_COUNTER);

        return layout_mouad;
    }

    @Override
    public void onResume() {
        super.onResume();

        if (stepCounterSensor_mouad == null) {
            textView_mouad.setText("Capteur de pas indisponible (Mouad).");
            return;
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q
                && ContextCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.ACTIVITY_RECOGNITION)
                != PackageManager.PERMISSION_GRANTED) {

            permissionLauncher_mouad.launch(Manifest.permission.ACTIVITY_RECOGNITION);
        } else {
            startSensor_mouad();
        }
    }

    private void startSensor_mouad() {
        sensorManager_mouad.registerListener(
                this,
                stepCounterSensor_mouad,
                SensorManager.SENSOR_DELAY_NORMAL);
    }

    @Override
    public void onPause() {
        super.onPause();
        sensorManager_mouad.unregisterListener(this);
    }

    @Override
    public void onSensorChanged(SensorEvent event_mouad) {
        float totalStepsSinceBoot_mouad = event_mouad.values[0];

        if (initialSteps_mouad < 0) {
            initialSteps_mouad = totalStepsSinceBoot_mouad;
        }

        int sessionSteps_mouad = (int) (totalStepsSinceBoot_mouad - initialSteps_mouad);

        textView_mouad.setText(String.format(Locale.US,
                "Pas depuis le dernier redémarrage : %d\n\nPas de la session (Mouad) : %d",
                (int) totalStepsSinceBoot_mouad, sessionSteps_mouad));
    }

    @Override
    public void onAccuracyChanged(Sensor sensor_mouad, int accuracy_mouad) {
    }
}
