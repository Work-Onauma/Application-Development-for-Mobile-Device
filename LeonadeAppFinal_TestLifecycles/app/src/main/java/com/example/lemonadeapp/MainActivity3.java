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

public class MainActivity3 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main3);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            Log.i("TestLifeCycle","...Main3Life on create...");
            return insets;
        });
    }
    @Override
    protected void onRestart() {
        super.onRestart();
        Log.i("TestLifeCycle","...Main3Life on restart...");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.i("TestLifeCycle","...Main3Life on destroy...");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.i("TestLifeCycle","...Main3Life on pause...");
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.i("TestLifeCycle","...Main3Life on start...");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.i("TestLifeCycle","...Main3Life on resume...");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.i("TestLifeCycle","...Main3Life on stop...");
    }

    public void goToEmptyglass(View v) {
        Toast t = Toast.makeText(this, "Lemon tree is clicked", Toast.LENGTH_SHORT);
        t.show();
        Intent i = new Intent(this, MainActivity4.class);
        startActivity(i);
        finish();
    }
}