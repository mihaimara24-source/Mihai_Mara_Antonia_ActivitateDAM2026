package com.example.lab4;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ActivityResultLauncher<Intent> adaugareLauncher;
    private ArrayList<MuzeuMaritim> listaMuzee;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        listaMuzee = new ArrayList<>();

        TextView tvRezultat = findViewById(R.id.tvRezultat);
        Button btnAdauga = findViewById(R.id.btnAdaugaMuzeu);
        Button btnVeziLista = findViewById(R.id.btnVeziLista);

        adaugareLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Bundle extras = result.getData().getExtras();
                        if (extras != null) {
                            MuzeuMaritim muzeu = new MuzeuMaritim();
                            muzeu.setDenumire(extras.getString("denumire"));
                            muzeu.setAnInfiintare(extras.getInt("an"));
                            muzeu.setAreGhid(extras.getBoolean("ghid"));
                            muzeu.setCategorieBilet(extras.getString("categorie"));

                            listaMuzee.add(muzeu);
                                
                            tvRezultat.setText("Număr muzee adăugate: " + listaMuzee.size() + "\n\nUltimul adăugat:\n" + muzeu.toString());
                            Toast.makeText(getApplicationContext(), "Muzeu adăugat în listă!", Toast.LENGTH_SHORT).show();
                        }
                    }
                }
        );

        btnAdauga.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AdaugareMuzeuActivity.class);
            adaugareLauncher.launch(intent);
        });
        
        btnVeziLista.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AfisareMuzee.class);
            intent.putExtra("lista_muzee", listaMuzee);
            startActivity(intent);
        });
    }
}