package com.example.lab4;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Map;

public class FavoriteActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorite);

        ListView lvFavorite = findViewById(R.id.lvFavorite);

        SharedPreferences sp = getSharedPreferences("favorite", MODE_PRIVATE);
        Map<String, ?> toateFavoritele = sp.getAll();

        ArrayList<MuzeuMaritim> listaFavorite = new ArrayList<>();

        for (Object valoare : toateFavoritele.values()) {

            String[] campuri = valoare.toString().split(";");
            if (campuri.length == 4) {
                MuzeuMaritim muzeu = new MuzeuMaritim();
                muzeu.setDenumire(campuri[0]);
                try {
                    muzeu.setAnInfiintare(Integer.parseInt(campuri[1]));
                } catch (NumberFormatException e) {
                    muzeu.setAnInfiintare(0);
                }
                muzeu.setCategorieBilet(campuri[2]);
                muzeu.setAreGhid(Boolean.parseBoolean(campuri[3]));
                listaFavorite.add(muzeu);
            }
        }

        MuzeuAdapter adapter = new MuzeuAdapter(getApplicationContext(), listaFavorite);
        lvFavorite.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        SetariHelper.aplica(this, findViewById(android.R.id.content));
    }
}