package com.example.lab4;

import android.os.Bundle;
import android.widget.ArrayAdapter;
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
        
        ArrayList<MuzeuMaritim> listaMuzee = (ArrayList<MuzeuMaritim>) getIntent().getSerializableExtra("lista_muzee");
        
        if (listaMuzee != null) {
            ArrayAdapter<MuzeuMaritim> adapter = new ArrayAdapter<>(
                    getApplicationContext(),
                    android.R.layout.simple_list_item_1,
                    listaMuzee
            );
            listView.setAdapter(adapter);

            listView.setOnItemClickListener((parent, view, position, id) -> {
                MuzeuMaritim muzeuSelectat = listaMuzee.get(position);
                Toast.makeText(getApplicationContext(), muzeuSelectat.toString(), Toast.LENGTH_SHORT).show();
            });

            listView.setOnItemLongClickListener((parent, view, position, id) -> {
                listaMuzee.remove(position);
                adapter.notifyDataSetChanged();
                Toast.makeText(getApplicationContext(), "Muzeu șters din listă!", Toast.LENGTH_SHORT).show();
                return true;
            });
        }
    }
}