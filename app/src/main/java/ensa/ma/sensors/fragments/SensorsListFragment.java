package ensa.ma.sensors.fragments;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import ensa.ma.sensors.utils.SensorFormatter;

import java.util.List;

public class SensorsListFragment extends Fragment {

    private SensorManager sensorManager_mouad;
    private LinearLayout container_mouad;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater_mouad,
            @Nullable ViewGroup parent_mouad,
            @Nullable Bundle savedInstanceState_mouad) {

        ScrollView scrollView_mouad = new ScrollView(requireContext());

        container_mouad = new LinearLayout(requireContext());
        container_mouad.setOrientation(LinearLayout.VERTICAL);
        container_mouad.setPadding(24, 24, 24, 24);

        scrollView_mouad.addView(container_mouad);

        sensorManager_mouad = (SensorManager)
                requireActivity().getSystemService(Context.SENSOR_SERVICE);

        displaySensors_mouad();

        return scrollView_mouad;
    }

    private void displaySensors_mouad() {
        List<Sensor> sensors_mouad = sensorManager_mouad.getSensorList(Sensor.TYPE_ALL);

        for (Sensor s_mouad : sensors_mouad) {
            TextView textView_mouad = new TextView(requireContext());
            textView_mouad.setText(SensorFormatter.format(s_mouad));
            textView_mouad.setTextSize(14);
            textView_mouad.setPadding(16, 16, 16, 16);

            container_mouad.addView(textView_mouad);

            View separator_mouad = new View(requireContext());
            separator_mouad.setLayoutParams(
                    new LinearLayout.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT,
                            2));

            separator_mouad.setBackgroundColor(0xFFE0E0E0);
            container_mouad.addView(separator_mouad);
        }
        
        TextView footer_mouad = new TextView(requireContext());
        footer_mouad.setText("\nRealise par CHARRAJ Mouad aka ZERO-XR7");
        footer_mouad.setTextSize(12);
        footer_mouad.setPadding(16, 16, 16, 16);
        container_mouad.addView(footer_mouad);
    }
}
