package com.example.healthrecord;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ViewExerciseActivity extends AppCompatActivity {

    TextView tvAvgSleepHours, tvAvgSleepTimes;
    SaveDate sd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_view_sleep);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvAvgSleepHours = findViewById(R.id.idTvAvgSleepHours);
        tvAvgSleepTimes = findViewById(R.id.idTvAvgSleepTimes);

        sd = new SaveDate(getApplicationContext());

        // อ่านค่าจาก SharedPreferences
        float totalSleepHours = sd.readSleepHours();
        float totalSleepTimes = sd.readSleepTimes();

        // คำนวณค่าเฉลี่ย (หาร 2 ตามที่แจ้ง)
        float avgSleepHours = totalSleepHours / 2;
        float avgSleepTimes = totalSleepTimes / 2;

        // แสดงผลลัพธ์
        tvAvgSleepHours.setText(String.format("%.2f", avgSleepHours));
        tvAvgSleepTimes.setText(String.format("%.2f", avgSleepTimes));
    }
}
