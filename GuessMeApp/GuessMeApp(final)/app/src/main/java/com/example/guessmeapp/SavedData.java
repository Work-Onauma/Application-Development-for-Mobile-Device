package com.example.guessmeapp;

import android.content.Context;
import android.content.SharedPreferences;

public class SavedData {
    SharedPreferences sp;

    public SavedData(Context c) {
        sp = c.getSharedPreferences("com.example.guessme.GUESS_ME",Context.MODE_PRIVATE);
    }

    public void writeName(String name) {
        SharedPreferences.Editor e = sp.edit();
        e.putString("NAME_DATA", name);
        e.commit();
    }

    public void writeCount(int count) {
        SharedPreferences.Editor e = sp.edit();
        e.putInt("COUNT_DATA",count);
        e.commit();
    }

    public String readName() {
        String n;
        n = sp.getString("NAME_DATA",null);
        return n;
    }

    public int readCount() {
        int c;
        c = sp.getInt("COUNT_DATA",0);
        return c;
    }
}
