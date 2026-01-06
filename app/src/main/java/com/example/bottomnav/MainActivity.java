package com.example.bottomnav;

import android.os.Bundle;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import com.example.bottomnav.Profileefragment;
import com.example.bottomnav.R;
import com.example.bottomnav.Searchfragment;
import com.example.bottomnav.homefragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        bottomNavigationView = findViewById(R.id.bottom_nav);


        bottomNavigationView.setOnItemSelectedListener(item -> {

            Fragment fragment = null;

            if (item.getItemId() == R.id.home_nav) {
                fragment = new homefragment();
            } else if (item.getItemId() == R.id.profile_nav) {
                fragment = new Profileefragment();
            } else if (item.getItemId() == R.id.search_nav) {
                fragment = new Searchfragment();
            }

            if (fragment != null) {
                loadFragment(fragment);
                return true;
            }
            return false;

        });
    }
    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.framelayout, fragment)
                .commit();
    }
}



