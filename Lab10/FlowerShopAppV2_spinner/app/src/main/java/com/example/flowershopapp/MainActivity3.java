package com.example.flowershopapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity3 extends AppCompatActivity {

    TextView tvname,tvaddress,tvphone,tvnote,tvOrderItem,tvmet;

    int orderItemId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main3);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // ดึงค่า TextView
        tvname = findViewById(R.id.id_tv_name);
        tvaddress = findViewById(R.id.id_tv_address);
        tvphone = findViewById(R.id.id_tv_phone);
        tvnote = findViewById(R.id.id_tv_note);
        tvOrderItem = findViewById(R.id.id_tv_productName2);
        tvmet = findViewById(R.id.id_tv_met);
// รับ Intent ที่ส่งมา
        Intent i = getIntent();
        orderItemId = i.getIntExtra("PRODUCT_ID",0);

        switch (orderItemId) {
            case 1: tvOrderItem.setText("Daisy");
                break;
            case 2: tvOrderItem.setText("Lily");
                break;
            case 3: tvOrderItem.setText("Roses");
                break;
            default: tvOrderItem.setText("Nothing");
                break;
        }
        String str1 = i.getStringExtra("MESSAGE1");
        String str2 = i.getStringExtra("MESSAGE2");
        String str3 = i.getStringExtra("MESSAGE3");
        String str4 = i.getStringExtra("MESSAGE4");
        String str5 = i.getStringExtra("MESSAGE5");

// ตั้งค่าข้อความใน TextView
        tvname.setText(str1);
        tvaddress.setText(str2);
        tvphone.setText(str3);
        tvnote.setText(str4);
        tvmet.setText(str5);

    }
}