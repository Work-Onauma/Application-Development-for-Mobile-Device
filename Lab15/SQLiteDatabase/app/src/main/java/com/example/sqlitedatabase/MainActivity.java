package com.example.sqlitedatabase;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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
    }
    public void addPerson(View V){
        Intent i = new Intent(this, AddPersonActivity.class);
        startActivity(i);
    }
    public  void viewPerson(View v){
        Intent i = new Intent(this, ViewPersonActivity.class);
        startActivity(i);
    }

    public  void updatePerson(View v){
        Intent i = new Intent(this, UpdatePersonActivity.class);
        startActivity(i);
    }

    public  void deletePerson(View v){
        Intent i = new Intent(this, DeletePersonActivity.class);
        startActivity(i);
    }
}