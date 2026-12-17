package com.v2v.musicapp;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

public class SongAdapter extends ArrayAdapter<String> {

    private final Activity context;
    private final String[] songs;

    public SongAdapter(Activity context, String[] songs) {
        super(context, R.layout.item_song, songs);
        this.context = context;
        this.songs = songs;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View rowView = LayoutInflater.from(context).inflate(R.layout.item_song, parent, false);
        TextView songTitle = rowView.findViewById(R.id.songTitle);
        songTitle.setText(songs[position]);
        return rowView;
    }
}
