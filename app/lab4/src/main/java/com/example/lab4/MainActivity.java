package com.example.lab4;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ActivityResultLauncher<Intent> adaugareLauncher;
    private ArrayList<MuzeuMaritim> listaMuzee;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listaMuzee = new ArrayList<>();


        Button btnAdauga = findViewById(R.id.btnAdaugaMuzeu);
        Button btnVeziLista = findViewById(R.id.btnVeziLista);


        adaugareLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Bundle extras = result.getData().getExtras();
                        if (extras != null) {
                            MuzeuMaritim muzeu = extras.getParcelable("muzeu");
                            if (muzeu != null) {
                                listaMuzee.add(muzeu);


                                Toast.makeText(getApplicationContext(), "Muzeu adăugat în listă!", Toast.LENGTH_SHORT).show();
                            }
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
            intent.putParcelableArrayListExtra("lista_muzee", listaMuzee);
            startActivity(intent);
        });

        Button btnFavorite = findViewById(R.id.btnFavorite);
        btnFavorite.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FavoriteActivity.class);
            startActivity(intent);
        });

        Button btnSetari = findViewById(R.id.btnSetari);
        btnSetari.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SetariActivity.class);
            startActivity(intent);
        });

    }



    @Override
    protected void onResume() {
        super.onResume();
        SetariHelper.aplica(this, findViewById(android.R.id.content));
    }
}