package ensa.ma.sensors.fragments;

import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class HomeFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        LinearLayout layout_mouad = new LinearLayout(requireContext());
        layout_mouad.setOrientation(LinearLayout.VERTICAL);
        layout_mouad.setGravity(Gravity.CENTER);
        layout_mouad.setPadding(40, 40, 40, 40);

        TextView welcome_mouad = new TextView(requireContext());
        welcome_mouad.setText("Bienvenue dans l'application Sensors");
        welcome_mouad.setTextSize(24);
        welcome_mouad.setGravity(Gravity.CENTER);
        welcome_mouad.setTextColor(0xFF3F51B5); // Indigo

        TextView author_mouad = new TextView(requireContext());
        author_mouad.setText("\nRéalisé par CHARRAJ Mouad\naka ZERO-XR7");
        author_mouad.setTextSize(18);
        author_mouad.setGravity(Gravity.CENTER);

        layout_mouad.addView(welcome_mouad);
        layout_mouad.addView(author_mouad);

        return layout_mouad;
    }
}
