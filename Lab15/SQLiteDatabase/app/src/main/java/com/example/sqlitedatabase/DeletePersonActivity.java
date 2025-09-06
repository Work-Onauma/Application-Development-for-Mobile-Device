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

public class DeletePersonActivity extends AppCompatActivity {
    EditText etId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_delete_person);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        etId = findViewById(R.id.idETPersonId_Delete);
    }
    public void deleteData(View v){
        String strId = etId.getText().toString();
        int id = Integer.parseInt(strId);

        DBHelper dh = new DBHelper(getApplicationContext());
        SQLiteDatabase db = dh.getWritableDatabase();

        dh.deletePerson(id,db);
        dh.close();

        finish();

    }
}