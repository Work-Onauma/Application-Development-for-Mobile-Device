package com.example.flowershopapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {
    int orderItemId;
    TextView tvOrderItem;
    int deliveryType;
    Spinner SpphoneType;
    String strdeliveryType,strChoice;
    EditText etname,etaddress,etphone,etnote;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        etname = findViewById(R.id.id_et_name);
        etaddress = findViewById(R.id.id_et_address);
        etphone = findViewById(R.id.id_et_phone);
        etnote = findViewById(R.id.id_et_note);

        tvOrderItem = findViewById(R.id.id_tv_productName);
        SpphoneType = findViewById(R.id.id_sp_phoneType);

        ArrayAdapter<CharSequence> phonetypeArr = ArrayAdapter.createFromResource(this,R.array.phone_type,android.R.layout.simple_spinner_dropdown_item);
        SpphoneType.setAdapter(phonetypeArr);
        SpphoneType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                strChoice = parent.getItemAtPosition(position).toString();
                Toast.makeText(getApplicationContext(),"You select" + strChoice,Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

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
    }
    public void ChooseDelivery(View v){
        int id = v.getId();
        if (id == R.id.id_rb_Sameday) {
            deliveryType = 1;
            strdeliveryType = "same day delivery" ;
            Toast.makeText(this,"same day delivery",Toast.LENGTH_SHORT).show();
        } else if (id == R.id.id_rb_Nextday) {
            strdeliveryType = "next day delivery" ;
            deliveryType = 2;
            Toast.makeText(this,"next day delivery",Toast.LENGTH_SHORT).show();
        } else if (id == R.id.id_rb_pickup) {
            deliveryType = 3;
            strdeliveryType = "pick day delivery" ;
            Toast.makeText(this,"pick day delivery",Toast.LENGTH_SHORT).show();
        }
    }
    public void gotoPage3(View v) {
        // ดึงค่าจาก EditText
        String strname = etname.getText().toString();
        String straddress = etaddress.getText().toString();
        String strphone = etphone.getText().toString();
        String strnote = etnote.getText().toString();


        // ใช้ Intent เดียวในการส่งข้อมูล
        Intent i = new Intent(this, MainActivity3.class);
        i.putExtra("PRODUCT_ID", orderItemId);
        i.putExtra("MESSAGE1", strname);
        i.putExtra("MESSAGE2", straddress);
        i.putExtra("MESSAGE3", strphone);
        i.putExtra("MESSAGE4", strnote);
        i.putExtra("MESSAGE5", strdeliveryType);

        // เริ่มต้น Activity
        startActivity(i);
    }

}
