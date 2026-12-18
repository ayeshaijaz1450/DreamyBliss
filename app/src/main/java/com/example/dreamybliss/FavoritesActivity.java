package com.example.dreamybliss;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class FavoritesActivity extends AppCompatActivity {

    private DatabaseHelper databaseHelper;
    private RecyclerView recyclerView;
    private TextView txtEmpty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorites);

        databaseHelper = new DatabaseHelper(this);

        recyclerView = findViewById(R.id.rvFavorites);
        txtEmpty = findViewById(R.id.txtEmptyFavorites);
        ImageButton btnBack = findViewById(R.id.btnFavoritesBack);

        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        btnBack.setOnClickListener(v -> finish());

        loadFavorites();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (databaseHelper != null) {
            loadFavorites();
        }
    }

    private void loadFavorites() {
        ArrayList<Dessert> desserts =
                databaseHelper.getDesserts("", true);

        txtEmpty.setVisibility(
                desserts.isEmpty() ? View.VISIBLE : View.GONE
        );

        DessertAdapter adapter = new DessertAdapter(
                this,
                desserts,
                databaseHelper,
                dessert -> {
                    Intent intent = new Intent(this, DessertDetailActivity.class);
                    intent.putExtra("dessert_id", dessert.id);
                    startActivity(intent);
                },
                dessert -> {
                    databaseHelper.toggleFavorite(dessert.id);
                    loadFavorites();
                }
        );

        recyclerView.setAdapter(adapter);
    }
}