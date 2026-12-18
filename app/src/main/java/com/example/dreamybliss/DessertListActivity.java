package com.example.dreamybliss;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class DessertListActivity extends AppCompatActivity {

    private DatabaseHelper databaseHelper;
    private RecyclerView recyclerView;
    private EditText etSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dessert_list);

        databaseHelper = new DatabaseHelper(this);

        recyclerView = findViewById(R.id.rvDesserts);
        etSearch = findViewById(R.id.etListSearch);
        ImageButton btnBack = findViewById(R.id.btnBack);

        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        btnBack.setOnClickListener(v -> finish());

        loadDesserts("");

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
        ArrayList<Dessert> desserts =
                databaseHelper.getDesserts(query, false);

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
                    loadDesserts(etSearch.getText().toString());
                }
        );

        recyclerView.setAdapter(adapter);
    }
}