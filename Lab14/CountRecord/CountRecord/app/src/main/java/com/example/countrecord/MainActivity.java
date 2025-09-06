package com.example.countrecord;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private int num;
    TextView tvNum;
    SaveDate sd;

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

        sd = new SaveDate(getApplicationContext());

        tvNum = findViewById(R.id.idTvShowNumber);
        num = sd.readCountNum();
        String str = Integer.toString(num);
        tvNum.setText(str);

    }

    public void countUp(View v) {
        num++;
        String str = Integer.toString(num);
        tvNum.setText(str);

        sd.writeCountNum(num);
    }
    public void reset(View v) {
        num = 0;
        String str = Integer.toString(num);
        tvNum.setText(str);
        sd.writeCountNum(num);

    }
}