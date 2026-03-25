package com.example.week11;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.week11.databinding.ActivityMainBinding;
import com.example.week11.ui.ViewPagerAdapter;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewPagerAdapter adapter = new ViewPagerAdapter(this);
        binding.viewPager.setAdapter(adapter);

        new TabLayoutMediator(binding.tabLayout, binding.viewPager,
                (tab, position) -> {
                    if (position == 0) {
                        tab.setText("Teams");
                    } else if (position == 1) {
                        tab.setText("Players");
                    } else if (position == 2) {
                        tab.setText("Matches");
                    }
                }).attach();
    }
}