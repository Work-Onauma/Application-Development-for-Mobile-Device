package com.example.final_test;

import android.content.Intent;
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
    TextView tvNum1, tvNum2,tvNum3, tvSym,tvSym2 , tvAns;
    EditText etAns ;
    int num1,num2,sym,num3,sym2 , count = 1 , score = 0 ,realAns, userAns ,roundC ;

    String strUserAns ;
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
        tvNum3 = findViewById(R.id.id_tv_num3);

        tvSym = findViewById(R.id.id_tv_sym);
        tvSym2 = findViewById(R.id.id_tv_sym2);
        tvAns = findViewById(R.id.id_tv_ans);
        etAns = findViewById(R.id.id_et_ans);
        Random();

    }

public void Random(){
    num1 = (int)(Math.random()*20);
    num2 = (int)(Math.random()*20);
    num3 = (int)(Math.random()*20);
    sym = (int)(Math.random()*2)+1;
    sym2 = (int)(Math.random()*2)+1;

    tvNum1.setText(num1+"");
    tvNum2.setText(num2+"");
    tvNum3.setText(num3+"");

    if(sym == 1 && sym2 == 1){
        tvSym.setText("+");
        tvSym2.setText("+");
        realAns = num1 + num2 +num3 ;
    }else if(sym == 2 && sym2 == 1){
        tvSym.setText("-");
        tvSym2.setText("+");
        realAns = num1 - num2 + num3 ;
    }else if(sym == 1 && sym2 == 2){
        tvSym.setText("+");
        tvSym2.setText("-");
        realAns = num1 + num2 - num3 ;
    }else if(sym == 2 && sym2 == 2){
        tvSym.setText("-");
        tvSym2.setText("-");
        realAns = num1 - num2 - num3 ;
    }

}

    public void Check(View v){
        strUserAns = etAns.getText().toString();
        userAns = Integer.parseInt(strUserAns);

//        tvNum1.setText(realAns+"");
//        tvNum2.setText(userAns+"");

     if(count <= 10){


         if(userAns == realAns){
             tvAns.setText(userAns+"Correct");
             score++;
         }else{
             tvAns.setText(userAns+"Wrong , ans is "+realAns);
         }
         etAns.setText(null);
        if(count<10){
         Random();}
        else if(count>=10){
         go2page(v);
        }

     }
        count++;
     }

    public void go2page(View v){
        Intent i = new Intent(this, MainActivity2.class);
        i.putExtra("QUIZ_SCORE",score+"");
        startActivity(i);
    }


}


