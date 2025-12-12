package com.asdevelopers.freeflix;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

import java.io.File;
import java.util.ArrayList;


public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        replaceFragment(new ContinueWatchingFragment());

        BottomNavigationView bottomNavigationView = findViewById(R.id.nav_view);

        bottomNavigationView.setOnItemSelectedListener(item -> {
            switch (item.getItemId()) {
                case R.id.navigation_continue_watching:
                    replaceFragment(new ContinueWatchingFragment());
                    break;
                case R.id.navigation_browse:
                    replaceFragment(new BrowseFragment(MainActivity.this));
                    break;
                case R.id.navigation_search:
                    replaceFragment(new SearchFragment());
                    break;
            }

            return true;
        });

        askPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE, 101);
        askPermission(Manifest.permission.READ_EXTERNAL_STORAGE, 100);
        askPermission(Manifest.permission.INTERNET, 200);

    }

    private void askPermission(String permission, int reqCode) {
        if (ContextCompat.checkSelfPermission(MainActivity.this, permission) == PackageManager.PERMISSION_DENIED)
            ActivityCompat.requestPermissions(MainActivity.this, new String[]{permission}, reqCode);
    }

    private void replaceFragment(Fragment fragment) {
        FragmentManager manager = getSupportFragmentManager();
        FragmentTransaction transaction = manager.beginTransaction();
        transaction.replace(R.id.nav_host_fragment_activity_main, fragment);
        transaction.commit();
    }

}