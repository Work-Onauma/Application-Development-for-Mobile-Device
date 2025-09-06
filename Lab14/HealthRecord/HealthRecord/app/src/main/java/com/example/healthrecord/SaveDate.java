package com.example.healthrecord;

import android.content.Context;
import android.content.SharedPreferences;

public class SaveDate {
    SharedPreferences sp;

    public SaveDate(Context c) {
        sp = c.getSharedPreferences("com.example.healthrecord.HEALTH_RECORD_DATA", Context.MODE_PRIVATE);
    }

    public void writeSleepHours(float sleepHours) {
        SharedPreferences.Editor e = sp.edit();
        e.putFloat("SLEEP_HOURS_DATA", sleepHours);
        e.commit();
    }

    public void writeSleepTimes(float sleepTimes) {
        SharedPreferences.Editor e = sp.edit();
        e.putFloat("SLEEP_TIMES_DATA", sleepTimes);
        e.commit();
    }

    public float readSleepHours() {
        return sp.getFloat("SLEEP_HOURS_DATA", 0);
    }

    public float readSleepTimes() {
        return sp.getFloat("SLEEP_TIMES_DATA", 0);
    }
}
