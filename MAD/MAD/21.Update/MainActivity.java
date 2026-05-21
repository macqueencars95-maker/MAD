package com.example.a21update;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    DatabaseHelper myDb;
    EditText editId, editName, editEmail;
    Button btnUpdate, btnAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        myDb = new DatabaseHelper(this);

        editId = findViewById(R.id.editId);
        editName = findViewById(R.id.editName);
        editEmail = findViewById(R.id.editEmail);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnAdd = findViewById(R.id.btnAdd);

        updateData();
        addData();
    }

    public void updateData() {
        btnUpdate.setOnClickListener(v -> {
            boolean isUpdate = myDb.updateData(editId.getText().toString(),
                    editName.getText().toString(),
                    editEmail.getText().toString());
            if (isUpdate)
                Toast.makeText(MainActivity.this, "Data Updated", Toast.LENGTH_LONG).show();
            else
                Toast.makeText(MainActivity.this, "Data not Updated", Toast.LENGTH_LONG).show();
        });
    }

    public void addData() {
        btnAdd.setOnClickListener(v -> {
            boolean isInserted = myDb.insertData(editName.getText().toString(),
                    editEmail.getText().toString());
            if (isInserted)
                Toast.makeText(MainActivity.this, "Data Inserted", Toast.LENGTH_LONG).show();
            else
                Toast.makeText(MainActivity.this, "Data not Inserted", Toast.LENGTH_LONG).show();
        });
    }
}
