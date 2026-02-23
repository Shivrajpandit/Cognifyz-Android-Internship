package com.example.basicuilayout;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowInsetsController;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.helloworld.R;
import com.google.android.material.button.MaterialButton;

public class MainActivity extends AppCompatActivity {

    // UI element references
    private EditText etName;
    private EditText etFeedback;
    private CheckBox chkAndroid, chkDesign, chkBackend;
    private RadioGroup rgExperience;
    private SwitchCompat switchNotifications;
    private MaterialButton btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Enable edge-to-edge display
        EdgeToEdge.enable(this);

        // Step 1: Set the new Basic UI Layout screen
        setContentView(R.layout.activity_basic_ui_layout);

        // Apply window insets
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.uiMain), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Make status bar icons white (dark background)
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

        // ── Step 2: Get references to all UI elements by ID ──

        // TextView inputs
        etName          = findViewById(R.id.etName);
        etFeedback      = findViewById(R.id.etFeedback);

        // CheckBoxes
        chkAndroid      = findViewById(R.id.chkAndroid);
        chkDesign       = findViewById(R.id.chkDesign);
        chkBackend      = findViewById(R.id.chkBackend);

        // RadioGroup
        rgExperience    = findViewById(R.id.rgExperience);

        // Switch
        switchNotifications = findViewById(R.id.switchNotifications);

        // Step 1 (Button): Get a reference to the button using its ID
        btnSubmit       = findViewById(R.id.btnSubmit);

        // ── Step 2 (Button): Set a click listener on the button ──
        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Step 3 (Button): Display a Toast message when the button is clicked
                String name = etName.getText().toString().trim();

                // Validate name is not empty
                if (TextUtils.isEmpty(name)) {
                    Toast.makeText(
                            MainActivity.this,
                            getString(R.string.toast_name_empty),
                            Toast.LENGTH_SHORT
                    ).show();
                    return;
                }

                // Build a summary of what the user selected
                StringBuilder summary = new StringBuilder();
                summary.append("Hi, ").append(name).append("! 👋\n");

                // Collect interests from CheckBoxes
                StringBuilder interests = new StringBuilder();
                if (chkAndroid.isChecked()) interests.append("Android ");
                if (chkDesign.isChecked())  interests.append("Design ");
                if (chkBackend.isChecked()) interests.append("Backend ");
                if (interests.length() > 0) {
                    summary.append("Interests: ").append(interests.toString().trim()).append("\n");
                }

                // Collect experience level from RadioGroup
                int selectedId = rgExperience.getCheckedRadioButtonId();
                if      (selectedId == R.id.rbBeginner)     summary.append("Level: Beginner\n");
                else if (selectedId == R.id.rbIntermediate)  summary.append("Level: Intermediate\n");
                else if (selectedId == R.id.rbAdvanced)      summary.append("Level: Advanced\n");

                // Notifications preference
                summary.append("Notifications: ")
                       .append(switchNotifications.isChecked() ? "On 🔔" : "Off 🔕");

                // Show the Toast with the collected summary
                Toast.makeText(
                        MainActivity.this,
                        summary.toString(),
                        Toast.LENGTH_LONG
                ).show();
            }
        });
    }
}