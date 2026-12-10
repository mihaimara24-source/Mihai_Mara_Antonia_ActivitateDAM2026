package com.example.lab4;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

public class SetariHelper {

    public static final String PREFS = "setari";
    public static final String KEY_MARIME = "marime";
    public static final String KEY_CULOARE = "culoare";

    public static void aplica(Context context, View radacina) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        float marime = prefs.getFloat(KEY_MARIME, 16f);
        int culoare = prefs.getInt(KEY_CULOARE, Color.BLACK);
        aplicaRecursiv(radacina, marime, culoare);
    }

    private static void aplicaRecursiv(View view, float marime, int culoare) {
        if (view instanceof TextView) {
            ((TextView) view).setTextSize(marime);
            ((TextView) view).setTextColor(culoare);
        }
        if (view instanceof ViewGroup) {
            ViewGroup grup = (ViewGroup) view;
            for (int i = 0; i < grup.getChildCount(); i++) {
                aplicaRecursiv(grup.getChildAt(i), marime, culoare);
            }
        }
    }
}