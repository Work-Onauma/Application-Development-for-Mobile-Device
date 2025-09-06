package com.example.guessmeapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

public class MainActivity3 extends AppCompatActivity {
    SavedData sd;
    TextView tvShowName,tvShowCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);

        tvShowName = findViewById(R.id.idTvShowName);
        tvShowCount = findViewById(R.id.idTvShowCount);
        sd = new SavedData(getApplicationContext());

        String n = sd.readName();
        tvShowName.setText(n);

        int c = sd.readCount();
        tvShowCount.setText(c+"");
    }

    public void new_game(View v) {
        Intent i = new Intent(this, MainActivity.class);
        startActivity(i);
    }

    public  void  exit(View v) {
        finishAffinity();
    }
}