package com.example.mathquizapp;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
int num1,num2;
TextView tvNum1,tvNum2 ;

EditText etAns ;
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
        tvNum1 = findViewById(R.id.id_tv_num1);
        tvNum2 = findViewById(R.id.id_tv_num2);
        etAns = findViewById(R.id.id_et_answer);

        setQuestion();
    }

    public void setQuestion() {
        num1 =(int) (Math.random() * 100);
        num2 =(int) (Math.random() * 100);
        tvNum1.setText(""+num1);
        tvNum2.setText(""+num2);

    }
    public void checkAns(View v) {
        String strAns = etAns.getText().toString();
        int ans = Integer.parseInt(strAns);
        if(ans == (num1+num2))
            Toast.makeText(this,"Correct",Toast.LENGTH_SHORT).show();
        else
            Toast.makeText(this,"Wrong",Toast.LENGTH_SHORT).show();
    }
}