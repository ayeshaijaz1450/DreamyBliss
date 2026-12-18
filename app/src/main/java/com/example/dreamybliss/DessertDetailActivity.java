package com.example.dreamybliss;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DessertDetailActivity extends AppCompatActivity {

    private DatabaseHelper databaseHelper;
    private Dessert dessert;
    private Button btnFavorite;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dessert_detail);

        databaseHelper = new DatabaseHelper(this);

        ImageButton btnBack = findViewById(R.id.btnDetailBack);
        ImageView imgDessert = findViewById(R.id.imgDetailDessert);

        TextView txtName = findViewById(R.id.txtDetailName);
        TextView txtDescription = findViewById(R.id.txtDetailDescription);
        TextView txtTime = findViewById(R.id.txtDetailTime);
        TextView txtIngredients = findViewById(R.id.txtIngredients);
        TextView txtSteps = findViewById(R.id.txtSteps);

        btnFavorite = findViewById(R.id.btnDetailFavorite);

        btnBack.setOnClickListener(v -> finish());

        int dessertId = getIntent().getIntExtra("dessert_id", -1);
        dessert = databaseHelper.getDessert(dessertId);

        if (dessert == null) {
            finish();
            return;
        }

        txtName.setText(dessert.name);
        txtDescription.setText(dessert.description);
        txtTime.setText(dessert.time);
        txtIngredients.setText(dessert.ingredients);
        txtSteps.setText(dessert.steps);

        ImageLoader.load(dessert.imageUrl, imgDessert);

        updateFavoriteButton();

        btnFavorite.setOnClickListener(v -> {
            databaseHelper.toggleFavorite(dessert.id);
            updateFavoriteButton();
        });
    }

    private void updateFavoriteButton() {
        boolean favorite = databaseHelper.isFavorite(dessert.id);

        btnFavorite.setText(
                favorite ? "♥  Saved to Favorites" : "♡  Add to Favorites"
        );
    }
}