package com.example.sqlitedatabase;

import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AddPersonActivity extends AppCompatActivity {
    EditText etId,etName,etEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_person);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        etId = findViewById(R.id.idETPersonId);
        etName = findViewById(R.id.idETPersonName);
        etEmail = findViewById(R.id.idETPersonEmail);
    }
    public  void save(View v) {
        String strId = etId.getText().toString();
        int id = Integer.parseInt(strId);

        String strName = etName.getText().toString();

        String strEmail = etEmail.getText().toString();

        DBHelper dh = new DBHelper(getApplicationContext());
        SQLiteDatabase db = dh.getWritableDatabase();

        dh.addPerson(id,strName,strEmail,db);
        dh.close();
        finish();

        etId.setText("");
        etName.setText("");
        etEmail.setText("");

    }
}