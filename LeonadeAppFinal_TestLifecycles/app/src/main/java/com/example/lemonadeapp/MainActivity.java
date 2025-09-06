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

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            Log.i("TestLifeCycle","...Main1Life on restart...");
            return insets;
        });
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.i("TestLifeCycle","...Main1Life on restart...");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.i("TestLifeCycle","...Main1Life on destroy...");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.i("TestLifeCycle","...Main1Life on pause...");
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.i("TestLifeCycle","...Main1Life on start...");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.i("TestLifeCycle","...Main1Life on resume...");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.i("TestLifeCycle","...Main1Life on stop...");
    }

    public void goToLemon(View v) {
        Toast t = Toast.makeText(this, "Lemon tree is clicked", Toast.LENGTH_SHORT);
        t.show();
        Intent i = new Intent(this, MainActivity2.class);
        startActivity(i);
        finish();
    }
}