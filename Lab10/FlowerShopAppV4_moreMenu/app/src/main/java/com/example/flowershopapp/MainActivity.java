package com.example.flowershopapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    int orderItem;

    Toolbar tbMainToolbar;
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

        tbMainToolbar = findViewById(R.id.id_tb_Maintoolbar);
        setSupportActionBar(tbMainToolbar);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater mi = getMenuInflater();
        mi.inflate(R.menu.main_menu,menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.id_mi_order){
            Toast.makeText(this,"order menu item selected",Toast.LENGTH_SHORT).show();
            Intent i = new Intent(this, MainActivity2.class);
            i.putExtra("PRODUCT_ID",orderItem);
            startActivity(i);

            return true;
        }
        else
        if (id == R.id.id_mi_aboutus){
            Toast.makeText(this,"about us menu item selected",Toast.LENGTH_SHORT).show();
            return true;
        }
        else
            return super.onOptionsItemSelected(item);
    }

    public void buydaisy(View v){
        orderItem = 1;
    }
    public void buylily(View v){
        orderItem = 2;
    }
    public void buyRose(View v){
        orderItem = 3;
    }
    public  void goOrder(View v){
        Intent i = new Intent(this, MainActivity2.class);
        i.putExtra("PRODUCT_ID",orderItem);
        startActivity(i);
    }
}