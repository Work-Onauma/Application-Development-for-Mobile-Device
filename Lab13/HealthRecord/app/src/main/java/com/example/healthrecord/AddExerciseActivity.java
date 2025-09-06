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

    EditText etWalk, etJogging;
    SaveDate sd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_exercise);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        etWalk = findViewById(R.id.idEtWalk);
        etJogging = findViewById(R.id.idEtJogging);

        sd = new SaveDate(getApplicationContext());
    }
    public void save(View v) {
        float oldWalk = sd.readWalk();
        String strWalk = etWalk.getText().toString();
        float w = Float.parseFloat(strWalk);
        w = w + oldWalk;
        sd.writeWalk(w);

        float oldJogging = sd.readJogging();
        String strJogging = etJogging.getText().toString();
        float j = Float.parseFloat(strJogging);
        j = j + oldJogging;
        sd.writeJogging(j);

        finish();
    }
}