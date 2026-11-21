package com.example.lab8;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class AfisareActivity extends AppCompatActivity {

    private List<ImaginiMuzeu> lista = new ArrayList<>();
    private List<Bitmap> imagini = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_afisare);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        List<String> linkuriImagini=new ArrayList<>();

        linkuriImagini.add("https://thumb.wikimedia.org/wikipedia/commons/thumb/6/6b/Drassanes_de_Barcelona.jpg/960px-Drassanes_de_Barcelona.jpg?utm_source=en.wikipedia.org&utm_campaign=imageinfo&utm_content=thumbnail");
        linkuriImagini.add("https://thumb.wikimedia.org/wikipedia/commons/thumb/4/4a/PolandSzczecinSeaMuseum.JPG/960px-PolandSzczecinSeaMuseum.JPG?utm_source=en.wikipedia.org&utm_campaign=imageinfo&utm_content=thumbnail");
        linkuriImagini.add("https://thumb.wikimedia.org/wikipedia/commons/thumb/c/c5/Museo_mar%C3%ADtimo_%C3%93sv%C3%B6r%2C_Bolungarv%C3%ADk%2C_Vestfir%C3%B0ir%2C_Islandia%2C_2014-08-15%2C_DD_066.JPG/960px-Museo_mar%C3%ADtimo_%C3%93sv%C3%B6r%2C_Bolungarv%C3%ADk%2C_Vestfir%C3%B0ir%2C_Islandia%2C_2014-08-15%2C_DD_066.JPG?utm_source=en.wikipedia.org&utm_campaign=imageinfo&utm_content=thumbnail");
        linkuriImagini.add("https://thumb.wikimedia.org/wikipedia/commons/thumb/c/c5/Museo_mar%C3%ADtimo_%C3%93sv%C3%B6r%2C_Bolungarv%C3%ADk%2C_Vestfir%C3%B0ir%2C_Islandia%2C_2014-08-15%2C_DD_066.JPG/960px-Museo_mar%C3%ADtimo_%C3%93sv%C3%B6r%2C_Bolungarv%C3%ADk%2C_Vestfir%C3%B0ir%2C_Islandia%2C_2014-08-15%2C_DD_066.JPG?utm_source=en.wikipedia.org&utm_campaign=imageinfo&utm_content=thumbnail");
        linkuriImagini.add("https://thumb.wikimedia.org/wikipedia/commons/thumb/8/8a/Drassanes_barcelona.jpg/960px-Drassanes_barcelona.jpg?utm_source=en.wikipedia.org&utm_campaign=imageinfo&utm_content=thumbnail");


        Executor executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.myLooper());

        executor.execute(new Runnable() {
            @Override
            public void run() {
                for (String link : linkuriImagini) {
                    HttpURLConnection con = null;
                    try {
                        URL url = new URL(link);
                        con = (HttpURLConnection) url.openConnection();
                        con.setRequestProperty("User-Agent", "Mozilla/5.0");
                        InputStream is = con.getInputStream();
                        imagini.add(BitmapFactory.decodeStream(is));
                    } catch (Exception e) {
                        e.printStackTrace();
                    } finally {
                        if (con != null) {
                            con.disconnect();
                        }
                    }
                }

                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        if (imagini.size() >= 5) {
                            lista.add(new ImaginiMuzeu("Muzeul Maritim din Barcelona", imagini.get(0), "https://en.wikipedia.org/wiki/Maritime_Museum_of_Barcelona"));
                            lista.add(new ImaginiMuzeu("Muzeul Maritim din Polonia", imagini.get(1), "https://en.wikipedia.org/wiki/Barcelona_Royal_Shipyard"));
                            lista.add(new ImaginiMuzeu("Muzeul din Islanda", imagini.get(2), "https://en.wikipedia.org/wiki/Santa_Eul%C3%A0lia_(ship)"));
                            lista.add(new ImaginiMuzeu("Muzeu Maritim Islanda", imagini.get(3), "https://thumb.wikimedia.org/wikipedia/commons/thumb/c/c5/Museo_mar%C3%ADtimo_%C3%93sv%C3%B6r%2C_Bolungarv%C3%ADk%2C_Vestfir%C3%B0ir%2C_Islandia%2C_2014-08-15%2C_DD_066.JPG/960px-Museo_mar%C3%ADtimo_%C3%93sv%C3%B6r%2C_Bolungarv%C3%ADk%2C_Vestfir%C3%B0ir%2C_Islandia%2C_2014-08-15%2C_DD_066.JPG?utm_source=en.wikipedia.org&utm_campaign=imageinfo&utm_content=thumbnail"));
                            lista.add(new ImaginiMuzeu("Intrarea muzeului maritim Barcelona", imagini.get(4), "https://thumb.wikimedia.org/wikipedia/commons/thumb/8/8a/Drassanes_barcelona.jpg/960px-Drassanes_barcelona.jpg?utm_source=en.wikipedia.org&utm_campaign=imageinfo&utm_content=thumbnail"));

                            ListView lv = findViewById(R.id.imagini);
                            ImagineAdapter adapter = new ImagineAdapter(getApplicationContext(), R.layout.item_imagine_muzeu, lista);
                            lv.setAdapter(adapter);

                            lv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                                @Override
                                public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                                    Intent it = new Intent(getApplicationContext(), WebViewActivity.class);
                                    it.putExtra("link", lista.get(i).getLink());
                                    startActivity(it);
                                }
                            });
                        }
                    }
                });
            }
        });


    }
}