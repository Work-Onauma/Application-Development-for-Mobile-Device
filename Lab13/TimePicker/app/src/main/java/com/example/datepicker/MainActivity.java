package com.example.datepicker;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.DialogFragment;

public class MainActivity extends AppCompatActivity {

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
    }
    public void chooseDate(View v){
        DialogFragment df = new DatePickerFragment();
        df.show(getSupportFragmentManager(),"DATE_PICKER");
    }
    public void showDate(int year, int month, int day){
        String str;
        str = "Date selected : " + day + "/" + (month+1) + "/" +year;
        Toast.makeText(this,str,Toast.LENGTH_SHORT).show();
    }
    public void chooseTime(View v){
        DialogFragment df = new TimePickerFragment();
        df.show(getSupportFragmentManager(),"TIME_PICKER");
    }
    public void showTime(int hour, int minute){
        String str;
        str = "Time selected : " + hour + ":" + minute;
        Toast.makeText(this,str,Toast.LENGTH_SHORT).show();
    }
}