package com.example.simpleform;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.helloworld.R;
import com.google.android.material.button.MaterialButton;

public class MainActivity extends AppCompatActivity {

    private EditText etFullName;
    private EditText etEmail;
    private EditText etPhone;
    private EditText etMessage;
    private MaterialButton btnSubmit;
    private MaterialButton btnClear;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_simple_form);

        // Apply window insets so content is not hidden under system bars
        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.simpleFormMain), (v, insets) -> {
                    Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                    v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                    return insets;
                });

        // Keep status-bar icons white (dark background)
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.R) {
            getWindow().getInsetsController().setSystemBarsAppearance(
                    0, WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS);
        } else {
            getWindow().getDecorView().setSystemUiVisibility(
                    getWindow().getDecorView().getSystemUiVisibility()
                            & ~View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        }

        // ── Wire up views ──
        etFullName = findViewById(R.id.etFullName);
        etEmail    = findViewById(R.id.etEmail);
        etPhone    = findViewById(R.id.etPhone);
        etMessage  = findViewById(R.id.etMessage);
        btnSubmit  = findViewById(R.id.btnFormSubmit);
        btnClear   = findViewById(R.id.btnFormClear);

        // ── Submit button: validate → toast on success ──
        btnSubmit.setOnClickListener(v -> handleSubmit());

        // ── Clear button: reset all fields ──
        btnClear.setOnClickListener(v -> clearForm());
    }

    /**
     * Validates form fields and shows a success Toast if all are filled,
     * or an error Toast pinpointing the first empty/invalid field.
     */
    private void handleSubmit() {
        String name    = etFullName.getText().toString().trim();
        String email   = etEmail.getText().toString().trim();
        String phone   = etPhone.getText().toString().trim();
        String message = etMessage.getText().toString().trim();

        // ── Validation ──
        if (TextUtils.isEmpty(name)) {
            showError(etFullName, getString(R.string.form_toast_name_empty));
            return;
        }
        if (TextUtils.isEmpty(email)) {
            showError(etEmail, getString(R.string.form_toast_email_empty));
            return;
        }
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            showError(etEmail, getString(R.string.form_toast_email_invalid));
            return;
        }
        if (TextUtils.isEmpty(phone)) {
            showError(etPhone, getString(R.string.form_toast_phone_empty));
            return;
        }
        if (TextUtils.isEmpty(message)) {
            showError(etMessage, getString(R.string.form_toast_message_empty));
            return;
        }

        // ── All fields valid: show success toast ──
        String successMsg = getString(R.string.form_toast_success, name);
        Toast.makeText(this, successMsg, Toast.LENGTH_LONG).show();
        hideKeyboard();
        clearForm();
    }

    /** Shows an error toast and focuses the offending field. */
    private void showError(EditText field, String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
        field.requestFocus();
    }

    /** Clears all EditText fields and resets focus. */
    private void clearForm() {
        etFullName.setText("");
        etEmail.setText("");
        etPhone.setText("");
        etMessage.setText("");
        etFullName.requestFocus();
        hideKeyboard();
        Toast.makeText(this, getString(R.string.form_toast_cleared), Toast.LENGTH_SHORT).show();
    }

    /** Hides the soft keyboard. */
    private void hideKeyboard() {
        View view = this.getCurrentFocus();
        if (view != null) {
            InputMethodManager imm =
                    (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }
}