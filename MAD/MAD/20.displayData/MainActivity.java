package com.example.a20displaydata;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.database.Cursor;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    DatabaseHelper dbHelper;
    ListView listView;
    Button btnAddData;
    ArrayList<String> userList;
    ArrayAdapter<String> adapter;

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

        dbHelper = new DatabaseHelper(this);
        listView = findViewById(R.id.listView);
        btnAddData = findViewById(R.id.btn_add_data);
        userList = new ArrayList<>();

        displayData();

        btnAddData.setOnClickListener(v -> {
            dbHelper.insertUser("User " + (userList.size() + 1));
            displayData();
        });
    }

    private void displayData() {
        userList.clear();
        Cursor cursor = dbHelper.getAllUsers();
        if (cursor.getCount() == 0) {
            userList.add("No data found");
        } else {
            while (cursor.moveToNext()) {
                // index 1 is for name column
                userList.add(cursor.getString(1));
            }
        }
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, userList);
        listView.setAdapter(adapter);
        cursor.close();
    }
}