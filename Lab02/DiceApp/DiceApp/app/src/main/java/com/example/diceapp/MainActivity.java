package com.example.diceapp;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    ImageView iv_dice;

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

        iv_dice = findViewById(R.id.id_iv_dice);

    }
    public void rollDice(View v){
        int n = (int) (Math.random()*6) + 1;

        //Toast t = Toast.makeText(this, "hello" + n, Toast.LENGTH_SHORT);
        //t.show();
        switch (n) {
            case 1: iv_dice.setImageResource(R.drawable.dice_1);
                    break;
            case 2: iv_dice.setImageResource(R.drawable.dice_2);
                    break;
            case 3: iv_dice.setImageResource(R.drawable.dice_3);
                    break;
            case 4: iv_dice.setImageResource(R.drawable.dice_4);
                    break;
            case 5: iv_dice.setImageResource(R.drawable.dice_5);
                    break;
            case 6: iv_dice.setImageResource(R.drawable.dice_6);
                    break;

        }

    }
}
