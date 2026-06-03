package ensa.ma.sensors;

import android.hardware.Sensor;
import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;

import com.google.android.material.navigation.NavigationView;

import ensa.ma.sensors.fragments.ActivityRecognitionFragment;
import ensa.ma.sensors.fragments.CompassFragment;
import ensa.ma.sensors.fragments.HomeFragment;
import ensa.ma.sensors.fragments.MotionSensorFragment;
import ensa.ma.sensors.fragments.SensorGraphFragment;
import ensa.ma.sensors.fragments.SensorsListFragment;
import ensa.ma.sensors.fragments.StepCounterFragment;

public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    private DrawerLayout drawer_mouad;

    @Override
    protected void onCreate(Bundle savedInstanceState_mouad) {
        super.onCreate(savedInstanceState_mouad);
        setContentView(R.layout.activity_main);

        Toolbar toolbar_mouad = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar_mouad);

        drawer_mouad = findViewById(R.id.drawer_layout);
        NavigationView navigationView_mouad = findViewById(R.id.nav_view);
        navigationView_mouad.setNavigationItemSelectedListener(this);

        ActionBarDrawerToggle toggle_mouad = new ActionBarDrawerToggle(
                this, drawer_mouad, toolbar_mouad, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawer_mouad.addDrawerListener(toggle_mouad);
        toggle_mouad.syncState();

        // Au démarrage, on affiche l'accueil (HomeFragment)
        // Réalisé par CHARRAJ Mouad
        if (savedInstanceState_mouad == null) {
            openFragment_mouad(new HomeFragment());
            navigationView_mouad.setCheckedItem(R.id.nav_home);
        }
    }

    private void openFragment_mouad(Fragment fragment_mouad) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment_mouad)
                .commit();
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item_mouad) {
        int id_mouad = item_mouad.getItemId();

        if (id_mouad == R.id.nav_home) {
            openFragment_mouad(new HomeFragment());
        } else if (id_mouad == R.id.menu_sensors) {
            openFragment_mouad(new SensorsListFragment());
        } else if (id_mouad == R.id.menu_temperature) {
            openFragment_mouad(SensorGraphFragment.newInstance(
                    Sensor.TYPE_AMBIENT_TEMPERATURE, "Température ambiante", "FIRST_VALUE"));
        } else if (id_mouad == R.id.menu_humidity) {
            openFragment_mouad(SensorGraphFragment.newInstance(
                    Sensor.TYPE_RELATIVE_HUMIDITY, "Humidité relative", "FIRST_VALUE"));
        } else if (id_mouad == R.id.menu_proximity) {
            openFragment_mouad(SensorGraphFragment.newInstance(
                    Sensor.TYPE_PROXIMITY, "Capteur de proximité", "FIRST_VALUE"));
        } else if (id_mouad == R.id.menu_magnetic) {
            openFragment_mouad(SensorGraphFragment.newInstance(
                    Sensor.TYPE_MAGNETIC_FIELD, "Champ magnétique", "MAGNITUDE"));
        } else if (id_mouad == R.id.menu_accelerometer) {
            openFragment_mouad(MotionSensorFragment.newInstance(
                    Sensor.TYPE_ACCELEROMETER, "Accéléromètre : x, y, z"));
        } else if (id_mouad == R.id.menu_gravity) {
            openFragment_mouad(MotionSensorFragment.newInstance(
                    Sensor.TYPE_GRAVITY, "Gravité : x, y, z"));
        } else if (id_mouad == R.id.menu_gyroscope) {
            openFragment_mouad(MotionSensorFragment.newInstance(
                    Sensor.TYPE_GYROSCOPE, "Gyroscope : rad/s"));
        } else if (id_mouad == R.id.menu_steps) {
            openFragment_mouad(new StepCounterFragment());
        } else if (id_mouad == R.id.menu_compass) {
            openFragment_mouad(new CompassFragment());
        } else if (id_mouad == R.id.menu_activity) {
            openFragment_mouad(new ActivityRecognitionFragment());
        }

        drawer_mouad.closeDrawer(GravityCompat.START);
        return true;
    }

    @Override
    public void onBackPressed() {
        if (drawer_mouad.isDrawerOpen(GravityCompat.START)) {
            drawer_mouad.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }
}
