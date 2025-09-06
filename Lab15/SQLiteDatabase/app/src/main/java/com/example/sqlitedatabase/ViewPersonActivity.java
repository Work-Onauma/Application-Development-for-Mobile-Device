package com.example.sqlitedatabase;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ViewPersonActivity extends AppCompatActivity {
    TextView tvViewPerson;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_view_person);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvViewPerson = findViewById(R.id.idTvViewPerson);
        showData();
    }
    public void showData(){
        int colId;
        DBHelper dh = new DBHelper(getApplicationContext());
        SQLiteDatabase db = dh.getReadableDatabase();

        Cursor c = dh.readPerson(db);
        String str = "";

        while (c.moveToNext() == true){
            colId = c.getColumnIndex("personId");
            int pId = c.getInt(colId);

            colId = c.getColumnIndex("personName");
            String strName = c.getString(colId);

            colId = c.getColumnIndex("personEmail");
            String strEmail = c.getString(colId);

            str = str + "Id : " + pId + "\n" + "Name :" + strName + "\n" + "Email :" + strEmail + "\n\n";

        }

        tvViewPerson.setText(str);
        dh.close();
    }
}