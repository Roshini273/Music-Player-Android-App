package com.v2v.musicapp;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView categoryRecyclerView;
    List<Category> categoryList;
    CategoryAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        categoryRecyclerView = findViewById(R.id.categoryRecyclerView);
        categoryList = new ArrayList<>();

        categoryList.add(new Category("Classical", R.drawable.classical));
        categoryList.add(new Category("Hip Hop", R.drawable.hiphop));
        categoryList.add(new Category("Jpop", R.drawable.jpop));
        categoryList.add(new Category("Spatial_audio", R.drawable.spatial_audio));
        categoryList.add(new Category("Indie", R.drawable.indie));
        categoryList.add(new Category("Hits", R.drawable.hits));
        categoryList.add(new Category("Chart", R.drawable.chart));
        categoryList.add(new Category("Sing", R.drawable.sing));
        categoryList.add(new Category("Bollywood", R.drawable.bollywood));
        categoryList.add(new Category("Lovemasup", R.drawable.lovemasup));










        adapter = new CategoryAdapter(this, categoryList);
        categoryRecyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        categoryRecyclerView.setAdapter(adapter);
    }
}
