package com.example.basicdatabaseusage;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.helloworld.R;
import com.google.android.material.button.MaterialButton;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * Task 7 — Basic Database Usage
 *
 * Step 1: DatabaseHelper manages SQLite creation/versioning.
 * Step 2: This activity stores and retrieves UserPreference records.
 */
public class MainActivity extends AppCompatActivity {

    // ── UI references ──
    private EditText      etUsername;
    private RadioGroup    rgTheme;
    private RadioGroup    rgFontSize;
    private SwitchCompat  switchNotifs;
    private MaterialButton btnSave;
    private MaterialButton btnDeleteAll;
    private LinearLayout  llRecordContainer;
    private TextView      tvEmpty;
    private TextView      tvRecordCount;

    // ── Database helper ──
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_database);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.dbMain), (v, insets) -> {
                    Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                    v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                    return insets;
                });

        // White status bar icons
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.R) {
            getWindow().getInsetsController().setSystemBarsAppearance(
                    0, WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS);
        } else {
            getWindow().getDecorView().setSystemUiVisibility(
                    getWindow().getDecorView().getSystemUiVisibility()
                            & ~View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        }

        // ── Wire up views ──
        etUsername        = findViewById(R.id.etDbUsername);
        rgTheme           = findViewById(R.id.rgTheme);
        rgFontSize        = findViewById(R.id.rgFontSize);
        switchNotifs      = findViewById(R.id.switchDbNotifs);
        btnSave           = findViewById(R.id.btnDbSave);
        btnDeleteAll      = findViewById(R.id.btnDbDeleteAll);
        llRecordContainer = findViewById(R.id.llRecordContainer);
        tvEmpty           = findViewById(R.id.tvDbEmpty);
        tvRecordCount     = findViewById(R.id.tvRecordCount);

        // ── Step 1: initialise the database helper ──
        dbHelper = new DatabaseHelper(this);

        // ── Button listeners ──
        btnSave.setOnClickListener(v -> savePreference());
        btnDeleteAll.setOnClickListener(v -> deleteAllRecords());

        // ── Step 2: load and display existing records on start ──
        refreshRecordList();
    }

    // ════════════════════════════════════════════════
    //  Step 2 — Store information (INSERT)
    // ════════════════════════════════════════════════

    private void savePreference() {
        String username = etUsername.getText().toString().trim();

        if (TextUtils.isEmpty(username)) {
            Toast.makeText(this, getString(R.string.db_toast_username_empty),
                    Toast.LENGTH_SHORT).show();
            etUsername.requestFocus();
            return;
        }

        // Resolve selected theme
        String theme = "Dark";
        if (rgTheme.getCheckedRadioButtonId() == R.id.rbThemeLight) {
            theme = "Light";
        }

        // Resolve selected font size
        String fontSize = "Medium";
        int fsId = rgFontSize.getCheckedRadioButtonId();
        if (fsId == R.id.rbSmall) fontSize = "Small";
        else if (fsId == R.id.rbLarge) fontSize = "Large";

        boolean notifs = switchNotifs.isChecked();
        String timestamp = new SimpleDateFormat("dd MMM yyyy, hh:mm a",
                Locale.getDefault()).format(new Date());

        UserPreference pref = new UserPreference(username, theme, fontSize, notifs, timestamp);

        // ── INSERT into SQLite ──
        long newId = dbHelper.insertPreference(pref);

        if (newId != -1) {
            Toast.makeText(this,
                    getString(R.string.db_toast_saved, username),
                    Toast.LENGTH_SHORT).show();
            // Reset form
            etUsername.setText("");
            rgTheme.check(R.id.rbThemeDark);
            rgFontSize.check(R.id.rbMedium);
            switchNotifs.setChecked(true);
            hideKeyboard();
            // ── Step 2: retrieve and refresh the displayed list ──
            refreshRecordList();
        } else {
            Toast.makeText(this, getString(R.string.db_toast_error),
                    Toast.LENGTH_SHORT).show();
        }
    }

    // ════════════════════════════════════════════════
    //  Step 2 — Retrieve information (SELECT ALL)
    // ════════════════════════════════════════════════

    private void refreshRecordList() {
        // Clear the container
        llRecordContainer.removeAllViews();

        // Read all rows from SQLite
        List<UserPreference> records = dbHelper.getAllPreferences();
        int count = records.size();

        // Update header count
        tvRecordCount.setText(count + (count == 1 ? " record" : " records"));

        if (count == 0) {
            tvEmpty.setVisibility(View.VISIBLE);
            return;
        }
        tvEmpty.setVisibility(View.GONE);

        // Build a card view for each record
        for (UserPreference pref : records) {
            addRecordView(pref);
        }
    }

    /** Inflates a compact record row and adds it to the container. */
    private void addRecordView(UserPreference pref) {
        // Outer wrapper
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.VERTICAL);
        row.setPadding(0, 0, 0, 16);

        // ── Line 1: "#{id}  username" ──
        TextView tvUser = new TextView(this);
        tvUser.setText("👤  " + pref.getUsername() + "  ·  #" + pref.getId());
        tvUser.setTextColor(0xFFFFFFFF);
        tvUser.setTextSize(14f);
        tvUser.setTypeface(tvUser.getTypeface(), android.graphics.Typeface.BOLD);

        // ── Line 2: details in muted colour ──
        String notifIcon = pref.isNotificationsOn() ? "🔔" : "🔕";
        TextView tvDetail = new TextView(this);
        tvDetail.setText("🎨 " + pref.getTheme()
                + "   🔡 " + pref.getFontSize()
                + "   " + notifIcon
                + "\n🕐 " + pref.getCreatedAt());
        tvDetail.setTextColor(0xB3FFFFFF); // white_70
        tvDetail.setTextSize(12f);
        tvDetail.setPadding(0, 4, 0, 0);

        // ── Divider ──
        View divider = new View(this);
        divider.setBackgroundColor(0x66FFFFFF); // white_40
        LinearLayout.LayoutParams divParams =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT, 1);
        divParams.topMargin = 8;

        row.addView(tvUser);
        row.addView(tvDetail);
        row.addView(divider, divParams);

        llRecordContainer.addView(row);
    }

    // ════════════════════════════════════════════════
    //  Step 2 — Delete all (DELETE ALL)
    // ════════════════════════════════════════════════

    private void deleteAllRecords() {
        int count = dbHelper.getCount();
        if (count == 0) {
            Toast.makeText(this, getString(R.string.db_toast_nothing_to_clear),
                    Toast.LENGTH_SHORT).show();
            return;
        }
        dbHelper.deleteAll();
        Toast.makeText(this, getString(R.string.db_toast_cleared),
                Toast.LENGTH_SHORT).show();
        refreshRecordList();
    }

    private void hideKeyboard() {
        View view = this.getCurrentFocus();
        if (view != null) {
            InputMethodManager imm =
                    (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override
    protected void onDestroy() {
        dbHelper.close();
        super.onDestroy();
    }
}