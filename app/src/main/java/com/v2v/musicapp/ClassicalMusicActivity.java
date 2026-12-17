package com.v2v.musicapp;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.v2v.musicapp.R;

public class ClassicalMusicActivity extends AppCompatActivity {

    ListView listView;
    String[] songs = {
            "Beethoven - Fur Elise",
            "Mozart - Symphony 40",
            "Bach - Air on the G String"
    };

    int[] songResIds = {
            R.raw.fur_elise,
            R.raw.sympony,
            R.raw.air_gstring
    };

    MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_classical_music);

        listView = findViewById(R.id.classicalListView);
        SongAdapter adapter = new SongAdapter(this, songs);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            if (mediaPlayer != null) {
                mediaPlayer.release();
            }

            mediaPlayer = MediaPlayer.create(ClassicalMusicActivity.this, songResIds[position]);
            mediaPlayer.start();

            Toast.makeText(this, "Playing: " + songs[position], Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    protected void onDestroy() {
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        super.onDestroy();
    }
}
