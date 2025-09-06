package com.example.countrecord;

import android.content.Context;
import android.content.SharedPreferences;

public class SaveDate {
    SharedPreferences sp;

    public SaveDate(Context c) {
        sp = c.getSharedPreferences("COUNT_RECORD_DATA", Context.MODE_PRIVATE);
    }
    ///การเขียน
    public void writeCountNum(int n) {
        SharedPreferences.Editor e = sp.edit();
        e.putInt("COUNT_NUM", n);
        e.commit();
    }

    ///การอ่าน
    public int  readCountNum() {
        int cn;
        cn = sp.getInt("COUNT_NUM", 0);
        return cn;
    }
}
