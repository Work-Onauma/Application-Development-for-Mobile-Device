package com.example.flowershopapp;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;

public class Orderpage extends AppCompatActivity {
    int orderItemId;
    TextView tvOrderItem, tvSelectedDate, tvSelectedTime;
    EditText etName, etAddress, etPhone, etNote;
    int deliveryType = 1; // ตั้งค่าเริ่มต้นเป็น Same Day
    Button btnPickDate, btnPickTime;
    String selectedDate = "", selectedTime = "";
    RadioGroup radioGroup;
    RadioButton rbSameDay, rbNextDate, rbPickup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_m2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // เชื่อมโยง UI
        tvOrderItem = findViewById(R.id.id_tv_productName);
        etName = findViewById(R.id.id_et_Name);
        etAddress = findViewById(R.id.id_et_Address);
        etPhone = findViewById(R.id.id_et_Phone);
        etNote = findViewById(R.id.id_et_Note);
        btnPickDate = findViewById(R.id.btn_pick_date);
        btnPickTime = findViewById(R.id.btn_pick_time);
        tvSelectedDate = findViewById(R.id.tv_selected_date);
        tvSelectedTime = findViewById(R.id.tv_selected_time);
        radioGroup = findViewById(R.id.radioGroup);
        rbSameDay = findViewById(R.id.id_rb_Sameday);
        rbNextDate = findViewById(R.id.id_rb_Nextday);
        rbPickup = findViewById(R.id.id_rb_Pickup);

        // ดึงข้อมูลสินค้าจาก Intent
        Intent i = getIntent();
        orderItemId = i.getIntExtra("PRODUCT_ID", 0);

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
                tvOrderItem.setText("Nothing");
                break;
        }

        // ตั้งค่าเริ่มต้นให้ปิดปุ่มเลือกวันและเวลา (เพราะ Same Day ไม่ต้องเลือก)
        btnPickDate.setEnabled(false);
        btnPickTime.setEnabled(false);

        // Listener สำหรับปุ่มเลือกวัน
        btnPickDate.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(this, (view, year1, month1, dayOfMonth) -> {
                selectedDate = dayOfMonth + "/" + (month1 + 1) + "/" + year1;
                tvSelectedDate.setText("Selected Date: " + selectedDate);
            }, year, month, day);
            datePickerDialog.show();
        });

        // Listener สำหรับปุ่มเลือกเวลา
        btnPickTime.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            int hour = calendar.get(Calendar.HOUR_OF_DAY);
            int minute = calendar.get(Calendar.MINUTE);

            TimePickerDialog timePickerDialog = new TimePickerDialog(this, (view, hourOfDay, minute1) -> {
                selectedTime = hourOfDay + ":" + minute1;
                tvSelectedTime.setText("Selected Time: " + selectedTime);
            }, hour, minute, true);
            timePickerDialog.show();
        });

        // Listener สำหรับ RadioButton
        radioGroup.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.id_rb_Sameday) {
                deliveryType = 1;
                btnPickDate.setEnabled(false);
                btnPickTime.setEnabled(false);
                selectedDate = "";
                selectedTime = "";
                tvSelectedDate.setText("Selected Date: -");
                tvSelectedTime.setText("Selected Time: -");
            } else {
                btnPickDate.setEnabled(true);
                btnPickTime.setEnabled(true);

                if (checkedId == R.id.id_rb_Nextday) {
                    deliveryType = 2;
                } else if (checkedId == R.id.id_rb_Pickup) {
                    deliveryType = 3;
                }
            }
        });
    }

    public void goOrderTwo(View view) {
        String strname = etName.getText().toString().trim();
        String straddress = etAddress.getText().toString().trim();
        String strphone = etPhone.getText().toString().trim();
        String strnote = etNote.getText().toString().trim();

        if (strname.isEmpty() || straddress.isEmpty() || strphone.isEmpty()) {
            Toast.makeText(this, "Please fill in all required fields.", Toast.LENGTH_SHORT).show();
            return;
        }

        // ตรวจสอบว่าเลือกวันและเวลาหรือยัง (เฉพาะ Next Date & Pickup)
        if ((deliveryType == 2 || deliveryType == 3) && (selectedDate.isEmpty() || selectedTime.isEmpty())) {
            Toast.makeText(this, "Please select a date and time.", Toast.LENGTH_SHORT).show();
            return;
        }

        Intent i = new Intent(this, M3.class);
        i.putExtra("Name_ID", strname);
        i.putExtra("Address_ID", straddress);
        i.putExtra("Phone_ID", strphone);
        i.putExtra("Note_ID", strnote);
        i.putExtra("DeliveryType_ID", deliveryType);
        i.putExtra("PRODUCT_ID", orderItemId);
        i.putExtra("Date_ID", selectedDate);
        i.putExtra("Time_ID", selectedTime);
        startActivity(i);
    }
}
