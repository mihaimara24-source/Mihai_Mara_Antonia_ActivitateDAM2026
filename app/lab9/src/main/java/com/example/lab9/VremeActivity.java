package com.example.lab9;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class VremeActivity extends AppCompatActivity {

    private static final String API_KEY = "";
    EditText etOras;
    Button btnCauta;
    TextView tvRezultat;

    Spinner spinnerZile;

    Executor executor = Executors.newSingleThreadExecutor();
    Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_vreme);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        etOras = findViewById(R.id.etOras);
        btnCauta = findViewById(R.id.btnCauta);
        tvRezultat = findViewById(R.id.tvRezultat);
        spinnerZile = findViewById(R.id.spinnerZile);

        String[] optiuni = {"1 zi", "5 zile"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, optiuni);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerZile.setAdapter(adapter);

        btnCauta.setOnClickListener(v -> {
            String oras = etOras.getText().toString().trim();
            if (oras.isEmpty()) {
                Toast.makeText(this, "Scrie orasul", Toast.LENGTH_SHORT).show();
                return;
            }
            tvRezultat.setText(R.string.se_cauta);


            String perioada;
            if (spinnerZile.getSelectedItemPosition() == 0) {
                perioada = "1day";
            } else {
                perioada = "5day";
            }
            cautaCheieOras(oras, perioada);
        });
    }

        private void cautaCheieOras(String oras, String perioada) {
            executor.execute(() -> {
                try {
                    String link = "https://dataservice.accuweather.com/locations/v1/cities/search?apikey="
                            + API_KEY + "&q=" + URLEncoder.encode(oras, "UTF-8");

                    URL url = new URL(link);
                    HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                    conn.setRequestProperty("Authorization", "Bearer " + API_KEY);

                    BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                    StringBuilder builder = new StringBuilder("");
                    String linie;
                    while ((linie = reader.readLine()) != null) {
                        builder.append(linie);
                    }
                    reader.close();
                    conn.disconnect();


                    JSONArray vector = new JSONArray(builder.toString());
                    if (vector.length() == 0) {
                        handler.post(() -> tvRezultat.setText("Orasul nu a fost gasit"));
                        return;
                    }
                    JSONObject obiect = vector.getJSONObject(0);
                    String cheieOras = obiect.getString("Key");

                    Log.d("VREME", "Cheia orasului: " + cheieOras);

                    obtineVremea(cheieOras, perioada);

                } catch (Exception e) {
                    e.printStackTrace();
                    handler.post(() -> tvRezultat.setText("Eroare: " + e.getMessage()));
                }
            });
        }

    private void obtineVremea(String cheieOras, String perioada) throws Exception {
        String link = "https://dataservice.accuweather.com/forecasts/v1/daily/"
                + perioada + "/" + cheieOras + "?apikey=" + API_KEY + "&metric=true";

        URL url = new URL(link);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestProperty("Authorization", "Bearer " + API_KEY);

        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder builder = new StringBuilder("");
        String linie;
        while ((linie = reader.readLine()) != null) {
            builder.append(linie);
        }
        reader.close();
        conn.disconnect();

        JSONObject raspuns = new JSONObject(builder.toString());
        JSONArray zile = raspuns.getJSONArray("DailyForecasts");

        StringBuilder rezultat = new StringBuilder("Cheia orasului: " + cheieOras + "\n");

        for (int i = 0; i < zile.length(); i++) {
            JSONObject zi = zile.getJSONObject(i);
            String data = zi.getString("Date").substring(0, 10);
            JSONObject temperatura = zi.getJSONObject("Temperature");
            double minima = temperatura.getJSONObject("Minimum").getDouble("Value");
            double maxima = temperatura.getJSONObject("Maximum").getDouble("Value");

            rezultat.append("\n").append(data)
                    .append(": min ").append(minima).append(" °C")
                    .append(", max ").append(maxima).append(" °C");
        }

        String text = rezultat.toString();
        handler.post(() -> tvRezultat.setText(text));
    }

}