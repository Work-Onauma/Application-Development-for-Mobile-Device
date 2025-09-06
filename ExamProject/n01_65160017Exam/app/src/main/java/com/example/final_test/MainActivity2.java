package com.example.final_test;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {

    TextView tvScore, tvBest, tvBad, tvAvg, tvRound;
    Button btnRestart, btnClose, btnClear;
    int score, max, min, round;
    float avg;
    SaveData sd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize SharedPreferences helper
        sd = new SaveData(getApplicationContext());

        // Bind UI elements
        tvScore = findViewById(R.id.id_tv_score);
        tvBest = findViewById(R.id.id_tv_bestS);
        tvBad = findViewById(R.id.id_tv_badS);
        tvAvg = findViewById(R.id.id_tv_avgS);
        tvRound = findViewById(R.id.id_tv_Round);


        // Get the score from Intent
        Intent i = getIntent();
        String strScore = i.getStringExtra("QUIZ_SCORE");

        if (strScore == null || strScore.isEmpty()) {
            strScore = "0"; // Default value if no score is received
        }

        score = Integer.parseInt(strScore);
        tvScore.setText(strScore);
        Toast.makeText(this, "Score: " + score, Toast.LENGTH_SHORT).show();

        // Retrieve stored values
        max = sd.readMax();
        min = sd.readMin();
        avg = sd.readAvg();
        round = sd.readRound() + 1; // Increment round count

        // Update max score if the new score is higher
        if (score > max) {
            sd.writeMax(score);
            max = score;
        }

        // Update min score (Ensure it tracks correctly)
        if (score < min || min == Integer.MAX_VALUE) {
            sd.writeMin(score);
            min = score;
        }

        // Update round count
        sd.writeRound(round);

        // Correct average calculation (with float support)
        float totalScore = (avg * (round - 1)) + score;
        avg = totalScore / round;
        sd.writeAvg(avg); // Store as float

        // Display updated values
        tvBest.setText(String.valueOf(max));
        tvBad.setText(String.valueOf(min));
        tvAvg.setText(String.format("%.2f", avg)); // Display with 2 decimal places
        tvRound.setText(String.valueOf(round));


    }

    // 🔄 Function to Restart the Activity
    public void restart(View v) {
        Intent i = new Intent(this, MainActivity.class); // Go back to MainActivity
        finish(); // Close the current activity
        startActivity(i); // Start the MainActivity
    }


    public void closeApp(View v) {
        finishAffinity(); // Closes all activities in the app
    }

    // 🗑 Function to Clear SharedPreferences Data
    public void clearData(View v) {
        SharedPreferences preferences = getSharedPreferences("COUNT_RECORD_DATA", MODE_PRIVATE);
        SharedPreferences.Editor editor = preferences.edit();
        editor.clear();  // Clears all saved data
        editor.apply();  // Apply changes (non-blocking)

        Toast.makeText(this, "All Data Cleared!", Toast.LENGTH_SHORT).show();
        max = sd.readMax();
        min = sd.readMin();
        avg = sd.readAvg();
        round = sd.readRound(); // Increment round count

        tvBest.setText(String.valueOf(max));
        tvBad.setText(String.valueOf(0));
        tvAvg.setText(String.format("%.2f", avg)); // Display with 2 decimal places
        tvRound.setText(String.valueOf(round));

    }

}
