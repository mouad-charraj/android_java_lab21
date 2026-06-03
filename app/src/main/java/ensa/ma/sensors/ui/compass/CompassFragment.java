package ensa.ma.sensors.ui.compass;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.Locale;

import ensa.ma.sensors.R;

/**
 * Boussole Pro réalisée par CHARRAJ Mouad
 */
public class CompassFragment extends Fragment implements SensorEventListener {

    private ImageView image_mouad;
    private float currentDegree_mouad = 0f;
    private SensorManager mSensorManager_mouad;
    
    // Pour un calcul précis, on utilise deux capteurs au lieu d'un seul déprécié
    private Sensor mAccel_mouad;
    private Sensor mMag_mouad;
    
    private float[] mLastAccel_mouad = new float[3];
    private float[] mLastMag_mouad = new float[3];
    private boolean mAccelSet_mouad = false;
    private boolean mMagSet_mouad = false;

    private TextView tvHeading_mouad;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mSensorManager_mouad = (SensorManager) requireActivity().getSystemService(Context.SENSOR_SERVICE);
        mAccel_mouad = mSensorManager_mouad.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        mMag_mouad = mSensorManager_mouad.getDefaultSensor(Sensor.TYPE_MAGNETIC_FIELD);
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_compass, container, false);
        image_mouad = root.findViewById(R.id.imageViewCompass);
        tvHeading_mouad = root.findViewById(R.id.tvHeading);
        
        // Style Mouad
        tvHeading_mouad.setTextSize(22);
        tvHeading_mouad.setTextColor(0xFFD81B60);
        
        return root;
    }

    @Override
    public void onResume() {
        super.onResume();
        mSensorManager_mouad.registerListener(this, mAccel_mouad, SensorManager.SENSOR_DELAY_GAME);
        mSensorManager_mouad.registerListener(this, mMag_mouad, SensorManager.SENSOR_DELAY_GAME);
    }

    @Override
    public void onPause() {
        super.onPause();
        mSensorManager_mouad.unregisterListener(this);
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        if (event.sensor.getType() == Sensor.TYPE_ACCELEROMETER) {
            System.arraycopy(event.values, 0, mLastAccel_mouad, 0, event.values.length);
            mAccelSet_mouad = true;
        } else if (event.sensor.getType() == Sensor.TYPE_MAGNETIC_FIELD) {
            System.arraycopy(event.values, 0, mLastMag_mouad, 0, event.values.length);
            mMagSet_mouad = true;
        }

        if (mAccelSet_mouad && mMagSet_mouad) {
            float[] R_mat = new float[9];
            float[] orientation = new float[3];
            
            // CALCUL MATHÉMATIQUE VÉRIFIÉ : Matrice de rotation
            if (SensorManager.getRotationMatrix(R_mat, null, mLastAccel_mouad, mLastMag_mouad)) {
                SensorManager.getOrientation(R_mat, orientation);
                
                // Azimuth (rotation autour de l'axe Z) en degrés
                float azimuthInRadians = orientation[0];
                float azimuthInDegrees = (float) Math.toDegrees(azimuthInRadians);
                
                // Normalisation entre 0 et 360
                float degree = (azimuthInDegrees + 360) % 360;

                tvHeading_mouad.setText(String.format(Locale.US, "Orientation (Mouad): %.1f° %s", 
                        degree, getDirection_mouad(degree)));

                // Animation fluide de la boussole
                RotateAnimation ra = new RotateAnimation(
                        currentDegree_mouad,
                        -degree,
                        Animation.RELATIVE_TO_SELF, 0.5f,
                        Animation.RELATIVE_TO_SELF, 0.5f);

                ra.setDuration(250);
                ra.setFillAfter(true);

                image_mouad.startAnimation(ra);
                currentDegree_mouad = -degree;
            }
        }
    }

    private String getDirection_mouad(float degree) {
        if (degree >= 337.5 || degree < 22.5) return "NORD";
        if (degree >= 22.5 && degree < 67.5) return "NE";
        if (degree >= 67.5 && degree < 112.5) return "EST";
        if (degree >= 112.5 && degree < 157.5) return "SE";
        if (degree >= 157.5 && degree < 202.5) return "SUD";
        if (degree >= 202.5 && degree < 247.5) return "SO";
        if (degree >= 247.5 && degree < 292.5) return "OUEST";
        return "NO";
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {}
}
