package com.example.final_test;

import android.content.Context;
import android.content.SharedPreferences;

public class SaveData {
    private final SharedPreferences sp;

    public SaveData(Context c) {
        sp = c.getSharedPreferences("COUNT_RECORD_DATA", Context.MODE_PRIVATE);
    }

    // Write Maximum Score
    public void writeMax(int n) {
        SharedPreferences.Editor e = sp.edit();
        e.putInt("MAX", n);
        e.commit();
    }

    // Read Maximum Score
    public int readMax() {
        return sp.getInt("MAX", 0);
    }

    // Write Minimum Score
    public void writeMin(int n) {
        SharedPreferences.Editor e = sp.edit();
        e.putInt("MIN", n);
        e.commit();
    }

    // Read Minimum Score (Default to large value for proper min tracking)
    public int readMin() {
        return sp.getInt("MIN", Integer.MAX_VALUE);
    }

    // Write Round Count
    public void writeRound(int n) {
        SharedPreferences.Editor e = sp.edit();
        e.putInt("ROUND", n);
        e.commit();
    }

    // Read Round Count
    public int readRound() {
        return sp.getInt("ROUND", 0);
    }

    // Write Average Score as Float
    public void writeAvg(float n) {
        SharedPreferences.Editor e = sp.edit();
        e.putInt("AVG", Float.floatToIntBits(n)); // Convert float to int bits
        e.commit();
    }

    // Read Average Score as Float
    public float readAvg() {
        return Float.intBitsToFloat(sp.getInt("AVG", Float.floatToIntBits(0.0f))); // Convert back to float
    }
}
