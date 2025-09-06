package com.example.lemonadeapp;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {
    int n;
    int count;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            Log.i("TestLifeCycle","...Main2Life on create...");
            return insets;
        });
        n = (int) (Math.random() * 6) +2;
        count = 0;
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.i("TestLifeCycle","...Main2Life on restart...");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.i("TestLifeCycle","...Main2Life on destroy...");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.i("TestLifeCycle","...Main2Life on pause...");
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.i("TestLifeCycle","...Main2Life on start...");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.i("TestLifeCycle","...Main2Life on resume...");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.i("TestLifeCycle","...Main2Life on stop...");
    }


    public void goToLemonade(View v) {
        count++;
        Toast t = Toast.makeText(this, "Total squeeze " + n + "times : squeeze " + count + "times" , Toast.LENGTH_SHORT);
        t.show();
        if (count >= n) {
            Intent i = new Intent(this, MainActivity3.class);
            startActivity(i);
            finish();
        }
    }
}