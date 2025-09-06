package com.example.counterapp;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private int count;
    private TextView tv_count;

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

        tv_count = findViewById(R.id.id_tv_count);

        // โหลดค่าที่บันทึกไว้เมื่อหมุนหน้าจอ
        if (savedInstanceState != null) {
            count = savedInstanceState.getInt("COUNT", 0);
        } else {
            count = 0;
        }
        tv_count.setText(String.valueOf(count));
    }

    public void countUP(View v) {
        count++;
        tv_count.setText(String.valueOf(count));
    }

    public void countdown(View v) {
        count--;
        tv_count.setText(String.valueOf(count));
    }

    public void reset(View v) {
        count = 0;
        tv_count.setText(String.valueOf(count));
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("COUNT", count); // บันทึกค่าตัวนับ
    }
}
