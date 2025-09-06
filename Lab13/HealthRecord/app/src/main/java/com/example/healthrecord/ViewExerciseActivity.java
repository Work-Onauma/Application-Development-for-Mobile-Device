package com.example.healthrecord;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ViewExerciseActivity extends AppCompatActivity {

    TextView tvTotalWalk, tvTotalJogging;
    SaveDate sd;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_view_exercise);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        tvTotalWalk = findViewById(R.id.idTvTotalWalk);
        tvTotalJogging = findViewById(R.id.idTvTotalJogging);

        sd = new SaveDate(getApplicationContext());

        float w = sd.readWalk();
        String strWalk = Float.toString(w);
        tvTotalWalk.setText(strWalk);

        float j = sd.readJogging();
        String strJogging = Float.toString(j);
        tvTotalJogging.setText(strJogging);
    }

}