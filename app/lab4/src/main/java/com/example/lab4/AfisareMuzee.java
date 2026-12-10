package com.example.lab4;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class AfisareMuzee extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_afisare_muzee);

        ListView listView = findViewById(R.id.listViewMuzee);
        MuzeuDao dao = AppDatabase.getInstance(this).muzeuDao();

        ArrayList<MuzeuMaritim> listaMuzee = new ArrayList<>(dao.getAll());

        ArrayList<MuzeuMaritim> dinIntent = getIntent().getParcelableArrayListExtra("lista_muzee");
        if (dinIntent != null) {
            for (MuzeuMaritim m : dinIntent) {
                if (m.getId() == 0) {
                    listaMuzee.add(m);
                }
            }
        }

        MuzeuAdapter adapter = new MuzeuAdapter(getApplicationContext(), listaMuzee);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            MuzeuMaritim muzeuSelectat = listaMuzee.get(position);

            if (muzeuSelectat.getId() != 0) {
                muzeuSelectat.setAreGhid(!muzeuSelectat.isAreGhid());
                dao.update(muzeuSelectat);
                adapter.notifyDataSetChanged();

                MuzeuMaritim dinBd = dao.getById(muzeuSelectat.getId());
                Toast.makeText(getApplicationContext(), dinBd.toString(), Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(getApplicationContext(), muzeuSelectat.toString(), Toast.LENGTH_SHORT).show();
            }
        });

        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            MuzeuMaritim muzeu = listaMuzee.get(position);

            SharedPreferences sp = getSharedPreferences("favorite", MODE_PRIVATE);
            SharedPreferences.Editor editor = sp.edit();
            editor.putString("muzeu_" + muzeu.getDenumire(),
                    muzeu.getDenumire() + ";" + muzeu.getAnInfiintare() + ";" +
                            muzeu.getCategorieBilet() + ";" + muzeu.isAreGhid());
            editor.commit();

            Toast.makeText(getApplicationContext(), "Adăugat la favorite!", Toast.LENGTH_SHORT).show();
            return true;
        });
    }
    @Override
    protected void onResume() {
        super.onResume();
        SetariHelper.aplica(this, findViewById(android.R.id.content));
    }
}