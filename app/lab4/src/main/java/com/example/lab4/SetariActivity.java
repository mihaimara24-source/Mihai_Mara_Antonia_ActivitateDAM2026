package com.example.lab4;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SetariActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_setari);

        EditText etMarime = findViewById(R.id.etMarime);
        RadioGroup rgCuloare = findViewById(R.id.rgCuloare);
        Button btnSalveaza = findViewById(R.id.btnSalveazaSetari);

        SharedPreferences sp = getSharedPreferences(SetariHelper.PREFS, MODE_PRIVATE);

        float marimeCurenta = sp.getFloat(SetariHelper.KEY_MARIME, 16f);
        int culoareCurenta = sp.getInt(SetariHelper.KEY_CULOARE, Color.BLACK);
        etMarime.setText(String.valueOf((int) marimeCurenta));
        if (culoareCurenta == Color.RED) rgCuloare.check(R.id.rbRosu);
        else if (culoareCurenta == Color.BLUE) rgCuloare.check(R.id.rbAlbastru);
        else if (culoareCurenta == Color.GREEN) rgCuloare.check(R.id.rbVerde);
        else rgCuloare.check(R.id.rbNegru);

        btnSalveaza.setOnClickListener(v -> {
            float marime;
            try {
                marime = Float.parseFloat(etMarime.getText().toString());
            } catch (NumberFormatException e) {
                marime = 16f;
            }

            int culoare;
            int selectat = rgCuloare.getCheckedRadioButtonId();
            if (selectat == R.id.rbRosu) culoare = Color.RED;
            else if (selectat == R.id.rbAlbastru) culoare = Color.BLUE;
            else if (selectat == R.id.rbVerde) culoare = Color.GREEN;
            else culoare = Color.BLACK;

            SharedPreferences.Editor editor = sp.edit();
            editor.putFloat(SetariHelper.KEY_MARIME, marime);
            editor.putInt(SetariHelper.KEY_CULOARE, culoare);
            editor.commit();

            Toast.makeText(getApplicationContext(), "Setări salvate!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        SetariHelper.aplica(this, findViewById(android.R.id.content));
    }
}