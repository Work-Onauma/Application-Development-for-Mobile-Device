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
    WordListAdapter wla;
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

        // เตรียมข้อมูลให้ listData
        listData = new LinkedList<>();
        listData.add("Capuccino");
        listData.add("Chocolate");
        listData.add("Mocca");
        listData.add("Latte");
        listData.add("Espresso");
        listData.add("Hot Milk");
        listData.add("Capuccino");
        listData.add("Chocolate");
        listData.add("Mocca");
        listData.add("Latte");
        listData.add("Espresso");
        listData.add("Hot Milk");
        listData.add("Capuccino");
        listData.add("Chocolate");
        listData.add("Mocca");
        listData.add("Latte");
        listData.add("Espresso");
        listData.add("Hot Milk");
        listData.add("Capuccino");
        listData.add("Chocolate");
        listData.add("Mocca");
        listData.add("Latte");
        listData.add("Espresso");
        listData.add("Hot Milk");
        listData.add("Capuccino");
        listData.add("Chocolate");
        listData.add("Mocca");
        listData.add("Latte");
        listData.add("Espresso");
        listData.add("Hot Milk");

        wla = new WordListAdapter(listData, this);
        rv.setAdapter(wla);
    }
}
