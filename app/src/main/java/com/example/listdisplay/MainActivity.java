package com.example.listdisplay;

import android.os.Bundle;
import android.view.View;
import android.view.WindowInsetsController;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.helloworld.R;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Enable edge-to-edge display
        EdgeToEdge.enable(this);

        // Step 1: Set the layout for this activity (new activity for list view)
        setContentView(R.layout.activity_list_display);

        // Apply window insets
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.listMain), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Make status bar icons white (for dark background)
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.R) {
            getWindow().getInsetsController().setSystemBarsAppearance(
                    0,
                    WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS
            );
        } else {
            getWindow().getDecorView().setSystemUiVisibility(
                    getWindow().getDecorView().getSystemUiVisibility()
                            & ~View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
            );
        }

        // Step 2a: Create static data to populate the list
        List<ListItem> items = new ArrayList<>();
        items.add(new ListItem("🎵", "Music",          "Listening to lo-fi & indie beats"));
        items.add(new ListItem("📚", "Reading",        "Tech books & science fiction"));
        items.add(new ListItem("🌍", "Travelling",     "Exploring new cities & cultures"));
        items.add(new ListItem("🍕", "Food",           "Pizza, biryani & street food"));
        items.add(new ListItem("💻", "Coding",         "Building apps with Android Studio"));
        items.add(new ListItem("🎮", "Gaming",         "RPGs and strategy games"));
        items.add(new ListItem("🏋️", "Fitness",        "Gym sessions & morning jogs"));
        items.add(new ListItem("📷", "Photography",   "Capturing everyday moments"));
        items.add(new ListItem("🎨", "Art & Design",  "UI/UX and digital illustration"));
        items.add(new ListItem("🌱", "Nature",         "Hiking trails & weekend walks"));

        // Step 2b: Get reference to the ListView element
        ListView listViewItems = findViewById(R.id.listViewItems);

        // Step 2c: Create the custom adapter and attach it to the ListView
        ListDisplayAdapter adapter = new ListDisplayAdapter(this, items);
        listViewItems.setAdapter(adapter);

        // Bonus: Show a toast when any item is tapped
        listViewItems.setOnItemClickListener((parent, view, position, id) -> {
            ListItem tapped = items.get(position);
            Toast.makeText(
                    this,
                    "You love " + tapped.getName() + "! " + tapped.getEmoji(),
                    Toast.LENGTH_SHORT
            ).show();
        });
    }
}