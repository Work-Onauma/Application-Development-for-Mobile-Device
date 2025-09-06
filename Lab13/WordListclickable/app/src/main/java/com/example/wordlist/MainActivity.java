package com.example.wordlist;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.LinkedList;

public class MainActivity extends AppCompatActivity {

    RecyclerView rv;
    RecyclerView.LayoutManager lm;
    WordLIstAdapter wla;
    LinkedList<String> listData;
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
        rv = findViewById(R.id.idRvWordList);
        lm = new LinearLayoutManager(this);
        rv.setLayoutManager(lm);

        listData = new LinkedList<String>();
        listData.add("Cappuccino");
        listData.add("Chocolate");
        listData.add("Mocha");
        listData.add("Latte");
        listData.add("Espresso");
        listData.add("Black Coffee");
        listData.add("Strawberry Cheesecake");
        listData.add("Green Tea");
        listData.add("Black Tea");
        listData.add("Thai Milk Tea");
        listData.add("Hot Milk");
        listData.add("Lemon Tea");
        listData.add("Kiwi Smoothie");
        listData.add("Strawberry Yogurt Smoothie");
        listData.add("Mixed Berry Smoothie");
        listData.add("Strawberry Smoothie");
        listData.add("Lychee Juice");


        wla = new WordLIstAdapter(listData, this);
        rv.setAdapter(wla);
    }
}
