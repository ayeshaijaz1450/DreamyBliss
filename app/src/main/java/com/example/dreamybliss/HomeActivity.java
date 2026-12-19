package com.example.dreamybliss;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class HomeActivity extends AppCompatActivity {

    private DatabaseHelper databaseHelper;
    private RecyclerView rvHome;
    private DessertAdapter adapter;
    private EditText etSearch;
    private TextView txtWelcome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        databaseHelper = new DatabaseHelper(this);

        rvHome = findViewById(R.id.rvHome);
        etSearch = findViewById(R.id.etSearch);
        txtWelcome = findViewById(R.id.txtWelcome);

        Button btnExplore = findViewById(R.id.btnExplore);
        Button navHome = findViewById(R.id.navHome);
        Button navFav = findViewById(R.id.navFav);
        Button navProfile = findViewById(R.id.navProfile);

        SharedPreferences preferences = getSharedPreferences("DreamyBlissPrefs", MODE_PRIVATE);
        String name = preferences.getString("name", "Dessert Lover");
        txtWelcome.setText("Sweet day, " + name + " ♡");

        rvHome.setLayoutManager(new GridLayoutManager(this, 2));
        rvHome.setNestedScrollingEnabled(false);

        loadDesserts("");

        btnExplore.setOnClickListener(v ->
                startActivity(new Intent(this, DessertListActivity.class)));

        navHome.setOnClickListener(v -> loadDesserts(""));

        navFav.setOnClickListener(v ->
                startActivity(new Intent(this, FavoritesActivity.class)));

        navProfile.setOnClickListener(v ->
                startActivity(new Intent(this, ProfileActivity.class)));

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                loadDesserts(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void loadDesserts(String query) {
        ArrayList<Dessert> desserts = databaseHelper.getDesserts(query, false);

        adapter = new DessertAdapter(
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
                    loadDesserts(etSearch.getText().toString());
                }
        );

        rvHome.setAdapter(adapter);
    }
}
