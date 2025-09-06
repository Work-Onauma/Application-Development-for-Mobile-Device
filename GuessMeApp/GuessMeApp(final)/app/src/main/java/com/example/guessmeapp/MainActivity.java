package com.example.guessmeapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import java.util.Random;

public class MainActivity extends AppCompatActivity {
    EditText etGuessNum;
    TextView tvShowMessage,tvShowAns;
    int compNum,count=0,num;
    SavedData sd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        etGuessNum = findViewById(R.id.idEtGuessNum);
        tvShowMessage = findViewById(R.id.idTvShowMessage);
        tvShowAns = findViewById(R.id.idTvShowAns);



        sd = new SavedData(getApplicationContext());



        compNum = (int) (Math.random() * 100); // สุ่ม 0-99
        tvShowAns.setText(String.valueOf(compNum));

    }


    public void check(View v) {
        count++;
        String strNum = etGuessNum.getText().toString();
        num = Integer.parseInt(strNum);
        etGuessNum.setText(null);
        if (compNum > num) {
            tvShowMessage.setText(num + " Lower");
        } else if (compNum < num) {
            tvShowMessage.setText(num + " Higher");
        }else {
            if (count > sd.readCount()) {
                tvShowMessage.setText(num + " Correct");

                Intent i = new Intent(this, MainActivity3.class);
                startActivity(i);
            } else {
                tvShowMessage.setText(num + " Correct");

                Intent i = new Intent(this, MainActivity2.class);
                i.putExtra("COUNT", count);
                startActivity(i);
            }
        }
    }
}