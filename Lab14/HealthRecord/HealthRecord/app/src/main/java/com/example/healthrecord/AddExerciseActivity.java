package com.example.healthrecord;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AddExerciseActivity extends AppCompatActivity {

    EditText etSleepHours, etSleepTimes;
    SaveDate sd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_sleep);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etSleepHours = findViewById(R.id.idEtSleepHours);
        etSleepTimes = findViewById(R.id.idEtSleepTimes);

        sd = new SaveDate(getApplicationContext());
    }

    public void save(View v) {
        float oldSleepHours = sd.readSleepHours();
        String strSleepHours = etSleepHours.getText().toString();
        float sHours = Float.parseFloat(strSleepHours);
        sHours += oldSleepHours;
        sd.writeSleepHours(sHours);

        float oldSleepTimes = sd.readSleepTimes();
        String strSleepTimes = etSleepTimes.getText().toString();
        float sTimes = Float.parseFloat(strSleepTimes);
        sTimes += oldSleepTimes;
        sd.writeSleepTimes(sTimes);

        finish();
    }
}
