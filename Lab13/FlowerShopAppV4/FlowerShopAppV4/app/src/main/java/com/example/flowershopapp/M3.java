package com.example.flowershopapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class M3 extends AppCompatActivity {
    int orderItemId, deliveryType;
    TextView tvOrderItem, tvDeliveryType, tvName, tvAddress, tvPhone, tvNote, tvDate, tvTime;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_m3);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // เชื่อมต่อ View
        tvOrderItem = findViewById(R.id.id_tv_productNametwo);
        tvDeliveryType = findViewById(R.id.id_tv_DeliveryType);
        tvName = findViewById(R.id.id_tv_Name);
        tvAddress = findViewById(R.id.id_tv_address);
        tvPhone = findViewById(R.id.id_tv_phone);
        tvNote = findViewById(R.id.id_tv_note);
        tvDate = findViewById(R.id.id_tv_date);
        tvTime = findViewById(R.id.id_tv_time);

        Intent i = getIntent();
        orderItemId = i.getIntExtra("PRODUCT_ID", 0);
        deliveryType = i.getIntExtra("DeliveryType_ID", 0);

        tvOrderItem.setText(i.getStringExtra("PRODUCT_NAME"));
        tvName.setText(i.getStringExtra("Name_ID"));
        tvAddress.setText(i.getStringExtra("Address_ID"));
        tvPhone.setText(i.getStringExtra("Phone_ID"));
        tvNote.setText(i.getStringExtra("Note_ID"));
        tvDate.setText("Delivery Date: " + i.getStringExtra("Date_ID"));
        tvTime.setText("Delivery Time: " + i.getStringExtra("Time_ID"));

        switch (orderItemId) {
            case 1:
                tvOrderItem.setText("Roses");
                break;
            case 2:
                tvOrderItem.setText("Lily");
                break;
            case 3:
                tvOrderItem.setText("Daisy");
                break;
            default:
                tvOrderItem.setText("ไม่พบสินค้า");
                break;
        }

        switch (deliveryType) {
            case 1:
                tvDeliveryType.setText("Same Day");
                break;
            case 2:
                tvDeliveryType.setText("Next Day");
                break;
            case 3:
                tvDeliveryType.setText("Pick Up");
                break;
            default:
                tvDeliveryType.setText("ไม่พบประเภทการจัดส่ง");
                break;
        }

    }

}
