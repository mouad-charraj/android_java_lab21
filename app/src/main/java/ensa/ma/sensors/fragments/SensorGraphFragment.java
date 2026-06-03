package ensa.ma.sensors.fragments;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import java.util.Locale;

import ensa.ma.sensors.views.LineChartView;

public class SensorGraphFragment extends Fragment implements SensorEventListener {

    private static final String ARG_SENSOR_TYPE = "sensor_type";
    private static final String ARG_TITLE = "title";
    private static final String ARG_MODE = "mode";

    private SensorManager sensorManager_mouad;
    private Sensor sensor_mouad;
    private TextView valueView_mouad;
    private LineChartView chartView_mouad;
    
    private int sensorType_mouad;
    private String title_mouad;
    private String mode_mouad;

    private final Handler simulationHandler_mouad = new Handler(Looper.getMainLooper());
    private float simulationTime_mouad = 0f;
    private boolean dataReceived_mouad = false;

    public static SensorGraphFragment newInstance(int sensorType, String title, String mode) {
        SensorGraphFragment fragment = new SensorGraphFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_SENSOR_TYPE, sensorType);
        args.putString(ARG_TITLE, title);
        args.putString(ARG_MODE, mode);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        sensorType_mouad = requireArguments().getInt(ARG_SENSOR_TYPE);
        title_mouad = requireArguments().getString(ARG_TITLE);
        mode_mouad = requireArguments().getString(ARG_MODE);

        sensorManager_mouad = (SensorManager) requireActivity().getSystemService(Context.SENSOR_SERVICE);
        sensor_mouad = sensorManager_mouad.getDefaultSensor(sensorType_mouad);

        LinearLayout root_mouad = new LinearLayout(requireContext());
        root_mouad.setOrientation(LinearLayout.VERTICAL);
        root_mouad.setPadding(40, 40, 40, 40);
        root_mouad.setBackgroundColor(0xFFFAFAFA);

        // Titre
        TextView tvTitle = new TextView(requireContext());
        tvTitle.setText(title_mouad);
        tvTitle.setTextSize(24);
        tvTitle.setTypeface(null, Typeface.BOLD);
        tvTitle.setTextColor(0xFF212121);
        tvTitle.setPadding(0, 0, 0, 30);
        root_mouad.addView(tvTitle);

        // Carte d'affichage
        CardView card = new CardView(requireContext());
        card.setRadius(15);
        card.setCardElevation(8);
        
        valueView_mouad = new TextView(requireContext());
        valueView_mouad.setText("En attente de données...");
        valueView_mouad.setTextSize(20);
        valueView_mouad.setPadding(30, 30, 30, 30);
        valueView_mouad.setTextColor(0xFFD81B60);
        card.addView(valueView_mouad);
        root_mouad.addView(card);

        // Graphique
        chartView_mouad = new LineChartView(requireContext());
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 600);
        p.setMargins(0, 40, 0, 20);
        chartView_mouad.setLayoutParams(p);
        root_mouad.addView(chartView_mouad);

        TextView footer = new TextView(requireContext());
        footer.setText("Réalisé par CHARRAJ Mouad aka ZERO-XR7");
        footer.setTextSize(12);
        footer.setGravity(Gravity.CENTER);
        root_mouad.addView(footer);

        return root_mouad;
    }

    @Override
    public void onResume() {
        super.onResume();
        dataReceived_mouad = false;
        if (sensor_mouad != null) {
            sensorManager_mouad.registerListener(this, sensor_mouad, SensorManager.SENSOR_DELAY_UI);
            // Déclenche la simulation si aucune donnée réelle n'arrive (cas de l'émulateur sans config)
            simulationHandler_mouad.postDelayed(() -> {
                if (!dataReceived_mouad) startSimulation_mouad();
            }, 2000);
        } else {
            startSimulation_mouad();
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        sensorManager_mouad.unregisterListener(this);
        simulationHandler_mouad.removeCallbacksAndMessages(null);
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        float val = event.values[0];
        // Calcul mathématique de la norme pour le champ magnétique
        if ("MAGNITUDE".equals(mode_mouad)) {
            val = (float) Math.sqrt(event.values[0]*event.values[0] + 
                                   event.values[1]*event.values[1] + 
                                   event.values[2]*event.values[2]);
        }
        
        // PROTECTION : On ignore les valeurs d'erreurs extrêmes de l'émulateur
        if (Math.abs(val) < 1000000) {
            dataReceived_mouad = true;
            updateUi_mouad(val, false);
        }
    }

    private void updateUi_mouad(float val, boolean isSimulated) {
        String status = isSimulated ? "(Simulation) " : "";
        valueView_mouad.setText(String.format(Locale.US, "Valeur %s: %.2f", status, val));
        chartView_mouad.addValue(val);
    }

    private void startSimulation_mouad() {
        simulationHandler_mouad.postDelayed(new Runnable() {
            @Override
            public void run() {
                simulationTime_mouad += 0.2f;
                // Génération d'une courbe sinusoïdale pour le test
                float v = 25f + (float)Math.sin(simulationTime_mouad)*5f;
                updateUi_mouad(v, true);
                simulationHandler_mouad.postDelayed(this, 300);
            }
        }, 300);
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {}
}
