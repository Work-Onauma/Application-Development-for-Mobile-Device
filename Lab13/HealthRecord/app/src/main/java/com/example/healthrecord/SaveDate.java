package com.example.healthrecord;

import android.content.Context;
import android.content.SharedPreferences;

public class SaveDate {
    SharedPreferences sp;
    public SaveDate(Context c) {
        sp = c.getSharedPreferences("com.example.healthrecord.HEALTH_RECORD_DATA", Context.MODE_PRIVATE);
    }
    public void writeWalk(float walk) {
        SharedPreferences.Editor e = sp.edit();
        e.putFloat("WALK_DATA", walk);
        e.commit();
    }
    public void writeJogging(float jogging) {
        SharedPreferences.Editor e = sp.edit();
        e.putFloat("JOGGING_DATA", jogging);
        e.commit();
    }
    public float readWalk() {
        float w;
        w = sp.getFloat("WALK_DATA", 0);
        return w;
    }
    public float readJogging() {
        float j;
        j = sp.getFloat("JOGGING_DATA", 0);
        return j;
    }
}
