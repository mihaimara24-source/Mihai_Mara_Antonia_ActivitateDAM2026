package com.example.lab8;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;
import java.util.zip.Inflater;

public class ImagineAdapter extends BaseAdapter {

    private Context context;
    private int layout;
    private List<ImaginiMuzeu> listaImagini;

    public ImagineAdapter(Context context, int layout, List<ImaginiMuzeu> listaImagini) {
        this.context = context;
        this.layout = layout;
        this.listaImagini = listaImagini;
    }

    @Override
    public int getCount() {

        return listaImagini.size();
    }

    @Override
    public Object getItem(int position) {

        return listaImagini.get(position);
    }

    @Override
    public long getItemId(int position) {

        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater= LayoutInflater.from(context);
        convertView=inflater.inflate(layout, parent, false);

        ImageView ivImagine=convertView.findViewById(R.id.imagineIV);
        TextView tvText=convertView.findViewById(R.id.textTV);
        ImaginiMuzeu item=(ImaginiMuzeu) getItem(position);

        ivImagine.setImageBitmap(item.getImagine());
        tvText.setText(item.getTextAfisat());


        return convertView;
    }
}
