package com.example.implementnavigation;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.WindowInsetsController;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.helloworld.R;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_navigation);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.navMain), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Ensure white status bar text
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.R) {
            getWindow().getInsetsController().setSystemBarsAppearance(
                    0, WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS);
        } else {
            getWindow().getDecorView().setSystemUiVisibility(
                    getWindow().getDecorView().getSystemUiVisibility()
                            & ~View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        }

        // Set up click listeners for smooth navigation
        findViewById(R.id.btnTask1).setOnClickListener(v -> navigateTo(com.example.helloworld.MainActivity.class));
        findViewById(R.id.btnTask2).setOnClickListener(v -> navigateTo(com.example.buttoninteraction.MainActivity.class));
        findViewById(R.id.btnTask3).setOnClickListener(v -> navigateTo(com.example.listdisplay.MainActivity.class));
        findViewById(R.id.btnTask4).setOnClickListener(v -> navigateTo(com.example.basicuilayout.MainActivity.class));
        findViewById(R.id.btnTask5).setOnClickListener(v -> navigateTo(com.example.fetchanddisplaydata.MainActivity.class));
        findViewById(R.id.btnTask6).setOnClickListener(v -> navigateTo(com.example.simpleform.MainActivity.class));
        findViewById(R.id.btnTask7).setOnClickListener(v -> navigateTo(com.example.basicdatabaseusage.MainActivity.class));
    }

    /**
     * Step 1 & 2: Launch the chosen activity with explicit Intent
     * and apply smooth sliding transition animations.
     */
    private void navigateTo(Class<?> targetActivity) {
        Intent intent = new Intent(this, targetActivity);
        startActivity(intent);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
    }
}