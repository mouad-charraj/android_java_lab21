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

import ensa.ma.sensors.views.LineChartView;

public class MotionSensorFragment extends Fragment implements SensorEventListener {

    private static final String ARG_SENSOR_TYPE = "sensor_type";
    private static final String ARG_TITLE = "title";

    private SensorManager sensorManager_mouad;
    private Sensor sensor_mouad;

    private TextView valuesView_mouad;
    private LineChartView chartView_mouad;

    private int sensorType_mouad;
    private String title_mouad;

    public static MotionSensorFragment newInstance(int sensorType_mouad, String title_mouad) {
        MotionSensorFragment fragment_mouad = new MotionSensorFragment();

        Bundle args_mouad = new Bundle();
        args_mouad.putInt(ARG_SENSOR_TYPE, sensorType_mouad);
        args_mouad.putString(ARG_TITLE, title_mouad);

        fragment_mouad.setArguments(args_mouad);
        return fragment_mouad;
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater_mouad,
            @Nullable ViewGroup parent_mouad,
            @Nullable Bundle savedInstanceState_mouad) {

        sensorType_mouad = requireArguments().getInt(ARG_SENSOR_TYPE);
        title_mouad = requireArguments().getString(ARG_TITLE);

        sensorManager_mouad = (SensorManager)
                requireActivity().getSystemService(Context.SENSOR_SERVICE);

        sensor_mouad = sensorManager_mouad.getDefaultSensor(sensorType_mouad);

        LinearLayout layout_mouad = new LinearLayout(requireContext());
        layout_mouad.setOrientation(LinearLayout.VERTICAL);
        layout_mouad.setPadding(24, 24, 24, 24);

        TextView titleView_mouad = new TextView(requireContext());
        titleView_mouad.setText(title_mouad);
        titleView_mouad.setTextSize(22);

        valuesView_mouad = new TextView(requireContext());
        valuesView_mouad.setTextSize(18);
        valuesView_mouad.setPadding(0, 24, 0, 24);

        chartView_mouad = new LineChartView(requireContext());
        chartView_mouad.setLayoutParams(
                new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        600));

        layout_mouad.addView(titleView_mouad);
        layout_mouad.addView(valuesView_mouad);
        layout_mouad.addView(chartView_mouad);

        TextView author_mouad = new TextView(requireContext());
        author_mouad.setText("\nRealise par CHARRAJ Mouad aka ZERO-XR7");
        author_mouad.setTextSize(12);
        layout_mouad.addView(author_mouad);

        return layout_mouad;
    }

    @Override
    public void onResume() {
        super.onResume();

        if (sensor_mouad != null) {
            sensorManager_mouad.registerListener(
                    this,
                    sensor_mouad,
                    SensorManager.SENSOR_DELAY_NORMAL);
        } else {
            valuesView_mouad.setText("Capteur indisponible sur ce dispositif (Mouad).");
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

        float magnitude_mouad = (float) Math.sqrt(x_mouad * x_mouad + y_mouad * y_mouad + z_mouad * z_mouad);

        valuesView_mouad.setText(
                "X : " + x_mouad + "\n"
                        + "Y : " + y_mouad + "\n"
                        + "Z : " + z_mouad + "\n"
                        + "Norme (Mouad) : " + magnitude_mouad);

        chartView_mouad.addValue(magnitude_mouad);
    }

    @Override
    public void onAccuracyChanged(Sensor sensor_mouad, int accuracy_mouad) {
    }
}
