package com.example.sqlitedatabase;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.Nullable;

public class DBHelper extends SQLiteOpenHelper {
    Context ct;
    public  static final String DATABASE_NAME = "FriendshipDB";
    public  static final int DATABASE_VERSION = 1;
    public DBHelper(Context c){
        super(c, DATABASE_NAME, null, DATABASE_VERSION);
        ct = c;
        //Log.d("Test_Database","FriendshipDB is created...");
        Toast.makeText(c,"FriendshipDB is created...",Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("create table person(personId integer primary key, personName text, personEmail text);");
        //Log.d("Test_Database","Table person is created...");
        Toast.makeText(ct,"Table person is created...",Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {

    }

    public  void  addPerson(int id, String name, String email, SQLiteDatabase db){
        ContentValues cv = new ContentValues();
        cv.put("personId",id);
        cv.put("personName",name);
        cv.put("personEmail",email);
        db.insert("person",null,cv);
        //Log.d("Test_Database","A person is inserted...");
        Toast.makeText(ct,"A person id =" + id +" is inserted...",Toast.LENGTH_SHORT).show();
    }

    public Cursor readPerson(SQLiteDatabase db){
        String[] strCols = {"personId", "personName", "personEmail"};
        Cursor c;
        //c = db.query("person", new String[]{"personId", "personName", "personEmail"}, null,null,null,null,null);
        c = db.query("person", strCols, null,null,null,null,null);
        return c;
    }

    public void updatePerson(int id, String name, String email, SQLiteDatabase db){
        ContentValues cv = new ContentValues();
        cv.put("personName",name);
        cv.put("personEmail",email);
        db.update("person",cv,"personId = " + id, null);
    }

    public  void  deletePerson(int id, SQLiteDatabase db){
        db.delete("person","personId = " + id,null);
    }

}
