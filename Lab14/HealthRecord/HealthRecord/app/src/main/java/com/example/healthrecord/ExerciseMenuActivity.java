package com.example.healthrecord;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ExerciseMenuActivity extends AppCompatActivity {

    SaveDate sd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sleep_menu);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        sd = new SaveDate(getApplicationContext());
    }

    public void add(View v) {
        Intent i = new Intent(this, AddExerciseActivity.class);
        startActivity(i);
    }

    public void view(View v) {
        Intent i = new Intent(this, ViewExerciseActivity.class);
        startActivity(i);
    }

    public void clear(View v) {
        sd.writeSleepHours(0);
        sd.writeSleepTimes(0);
    }
}
