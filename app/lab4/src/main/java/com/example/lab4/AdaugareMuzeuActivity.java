package com.example.lab4;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import androidx.appcompat.app.AppCompatActivity;

import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;

public class AdaugareMuzeuActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adaugare_muzeu);

        EditText etDenumire = findViewById(R.id.etDenumire);
        EditText etAn = findViewById(R.id.etAn);
        CheckBox cbGhid = findViewById(R.id.cbGhid);
        RadioGroup rgCategorie = findViewById(R.id.rgCategorie);
        Button btnSalveaza = findViewById(R.id.btnSalveaza);

        btnSalveaza.setOnClickListener(v -> {
            MuzeuMaritim muzeu = new MuzeuMaritim();

            muzeu.setDenumire(etDenumire.getText().toString());

            try {
                muzeu.setAnInfiintare(Integer.parseInt(etAn.getText().toString()));
            } catch (NumberFormatException e) {
                muzeu.setAnInfiintare(0);
            }

            muzeu.setAreGhid(cbGhid.isChecked());

            int selectedId = rgCategorie.getCheckedRadioButtonId();
            if (selectedId == R.id.rbVIP) {
                muzeu.setCategorieBilet("VIP");
            } else {
                muzeu.setCategorieBilet("Standard");
            }

            MuzeuDao dao = AppDatabase.getInstance(this).muzeuDao();
            long idGenerat = dao.insert(muzeu);
            muzeu.setId(idGenerat);

            salveazaInFisier(muzeu);


            Intent resultIntent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putParcelable("muzeu", muzeu);
            resultIntent.putExtras(bundle);
            setResult(RESULT_OK, resultIntent);
            finish();
        });
    }
    @Override
    protected void onResume() {
        super.onResume();
        SetariHelper.aplica(this, findViewById(android.R.id.content));
    }

    private void salveazaInFisier(MuzeuMaritim muzeu) {
        try {
            FileOutputStream fos = openFileOutput("muzee.txt", MODE_APPEND);
            OutputStreamWriter osw = new OutputStreamWriter(fos);
            BufferedWriter bw = new BufferedWriter(osw);
            bw.write(muzeu.toString());
            bw.newLine();
            bw.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}