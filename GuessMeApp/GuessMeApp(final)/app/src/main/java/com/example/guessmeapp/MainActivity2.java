package com.example.guessmeapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity2 extends AppCompatActivity {
    EditText etName;
    TextView tvShowName,tvShowCount;
    int scount;
    SavedData sd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        etName = findViewById(R.id.idEtName);
        tvShowName = findViewById(R.id.idTvShowName);
        tvShowCount = findViewById(R.id.idTvShowCount);


        sd = new SavedData(getApplicationContext());

        Intent i = getIntent();
        scount = i.getIntExtra("COUNT", 999);

        String n = sd.readName();
        tvShowName.setText(n);

        int c = sd.readCount();
        tvShowCount.setText(c+"");

    }

    public void save(View v) {
        String n = etName.getText().toString();

        int currentCount = sd.readCount();

        if (currentCount == 0 || scount < currentCount || scount == currentCount ) {
            sd.writeName(n);
            sd.writeCount(scount);
        }

        finish();

        Intent i = new Intent(this, MainActivity3.class);
        startActivity(i);
    }
}