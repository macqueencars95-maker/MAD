package com.example.a12gui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import android.widget.ToggleButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText etName, etEmail;
    private RadioGroup rgGender;
    private CheckBox cbCoding, cbSports;
    private ToggleButton toggleNotifications;
    private Button btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        
        // Handle window insets for edge-to-edge
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize UI components
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        rgGender = findViewById(R.id.rgGender);
        cbCoding = findViewById(R.id.cbCoding);
        cbSports = findViewById(R.id.cbSports);
        toggleNotifications = findViewById(R.id.toggleNotifications);
        btnRegister = findViewById(R.id.btnRegister);

        // RadioGroup Event Handler
        rgGender.setOnCheckedChangeListener((group, checkedId) -> {
            RadioButton rb = findViewById(checkedId);
            if (rb != null) {
                Toast.makeText(MainActivity.this, "Selected Gender: " + rb.getText(), Toast.LENGTH_SHORT).show();
            }
        });

        // CheckBox Event Handlers
        cbCoding.setOnCheckedChangeListener((buttonView, isChecked) -> {
            String status = isChecked ? "Selected" : "Deselected";
            Toast.makeText(MainActivity.this, "Coding " + status, Toast.LENGTH_SHORT).show();
        });

        cbSports.setOnCheckedChangeListener((buttonView, isChecked) -> {
            String status = isChecked ? "Selected" : "Deselected";
            Toast.makeText(MainActivity.this, "Sports " + status, Toast.LENGTH_SHORT).show();
        });

        // ToggleButton Event Handler
        toggleNotifications.setOnCheckedChangeListener((buttonView, isChecked) -> {
            String status = isChecked ? "Notifications Enabled" : "Notifications Disabled";
            Toast.makeText(MainActivity.this, status, Toast.LENGTH_SHORT).show();
        });

        // Button Click Event Handler
        btnRegister.setOnClickListener(v -> {
            String name = etName.getText().toString();
            String email = etEmail.getText().toString();
            
            int selectedGenderId = rgGender.getCheckedRadioButtonId();
            String gender = "Not Selected";
            if (selectedGenderId != -1) {
                RadioButton rb = findViewById(selectedGenderId);
                gender = rb.getText().toString();
            }

            StringBuilder interests = new StringBuilder();
            if (cbCoding.isChecked()) interests.append("Coding ");
            if (cbSports.isChecked()) interests.append("Sports ");
            if (interests.length() == 0) interests.append("None");

            String notificationStatus = toggleNotifications.isChecked() ? "On" : "Off";

            String result = "Name: " + name + "\nEmail: " + email + 
                           "\nGender: " + gender + "\nInterests: " + interests + 
                           "\nNotifications: " + notificationStatus;

            Toast.makeText(MainActivity.this, "Registration Successful!\n" + result, Toast.LENGTH_LONG).show();
        });
    }
}
