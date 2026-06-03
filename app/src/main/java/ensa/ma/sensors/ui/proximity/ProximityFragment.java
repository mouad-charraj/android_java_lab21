package ensa.ma.sensors.ui.proximity;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;

import java.util.ArrayList;

import ensa.ma.sensors.R;

public class ProximityFragment extends Fragment implements SensorEventListener {
    private LineChart chart;
    private SensorManager mSensorManager;
    private Sensor mProximitySensor;
    private final ArrayList<Entry> entries = new ArrayList<>();

    public ProximityFragment() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mSensorManager = (SensorManager) requireActivity().getSystemService(Context.SENSOR_SERVICE);
        mProximitySensor = mSensorManager.getDefaultSensor(Sensor.TYPE_PROXIMITY);
        if (mProximitySensor == null) {
            Toast.makeText(getContext(), R.string.message_neg, Toast.LENGTH_LONG).show();
        }
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_proximity, container, false);
        chart = root.findViewById(R.id.chart);
        return root;
    }

    private void addEntry(SensorEvent event) {
        entries.add(new Entry(entries.size(), event.values[0]));
        LineDataSet dataSet = new LineDataSet(entries, "Proximity - Time series");
        LineData data = new LineData(dataSet);
        Log.d("size", entries.size() + "");
        chart.setData(data);
        chart.notifyDataSetChanged();
        chart.invalidate();
    }

    @Override
    public void onResume() {
        super.onResume();
        if (mProximitySensor != null) {
            mSensorManager.registerListener(this, mProximitySensor, SensorManager.SENSOR_DELAY_NORMAL);
        }
        entries.clear();
    }

    @Override
    public void onPause() {
        super.onPause();
        mSensorManager.unregisterListener(this);
        entries.clear();
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        addEntry(event);
    }
}
