package com.example.dreamybliss;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class DessertAdapter extends RecyclerView.Adapter<DessertAdapter.DessertViewHolder> {

    public interface OnDessertClickListener {
        void onDessertClick(Dessert dessert);
    }

    public interface OnFavoriteClickListener {
        void onFavoriteClick(Dessert dessert);
    }

    private final Context context;
    private final ArrayList<Dessert> desserts;
    private final DatabaseHelper databaseHelper;
    private final OnDessertClickListener dessertListener;
    private final OnFavoriteClickListener favoriteListener;

    public DessertAdapter(
            Context context,
            ArrayList<Dessert> desserts,
            DatabaseHelper databaseHelper,
            OnDessertClickListener dessertListener,
            OnFavoriteClickListener favoriteListener) {

        this.context = context;
        this.desserts = desserts;
        this.databaseHelper = databaseHelper;
        this.dessertListener = dessertListener;
        this.favoriteListener = favoriteListener;
    }

    @NonNull
    @Override
    public DessertViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_dessert, parent, false);

        return new DessertViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull DessertViewHolder holder, int position) {

        Dessert dessert = desserts.get(position);

        holder.txtName.setText(dessert.name);
        holder.txtDescription.setText(dessert.description);
        holder.txtTime.setText(dessert.time);

        ImageLoader.load(dessert.imageUrl, holder.imgDessert);

        updateFavoriteIcon(holder, dessert);

        holder.itemView.setOnClickListener(v -> {
            if (dessertListener != null) {
                dessertListener.onDessertClick(dessert);
            }
        });

        holder.btnFavorite.setOnClickListener(v -> {
            if (favoriteListener != null) {
                favoriteListener.onFavoriteClick(dessert);
            }
        });
    }

    private void updateFavoriteIcon(
            DessertViewHolder holder, Dessert dessert) {

        boolean isFavorite = databaseHelper.isFavorite(dessert.id);

        holder.btnFavorite.setImageResource(
                isFavorite
                        ? android.R.drawable.btn_star_big_on
                        : android.R.drawable.btn_star_big_off
        );

        holder.btnFavorite.setContentDescription(
                isFavorite ? "Remove from favorites" : "Add to favorites"
        );
    }

    @Override
    public int getItemCount() {
        return desserts.size();
    }

    static class DessertViewHolder extends RecyclerView.ViewHolder {

        ImageView imgDessert;
        TextView txtName;
        TextView txtDescription;
        TextView txtTime;
        ImageButton btnFavorite;

        public DessertViewHolder(@NonNull View itemView) {
            super(itemView);

            imgDessert = itemView.findViewById(R.id.imgDessert);
            txtName = itemView.findViewById(R.id.txtDessertName);
            txtDescription = itemView.findViewById(R.id.txtDessertDesc);
            txtTime = itemView.findViewById(R.id.txtDessertTime);
            btnFavorite = itemView.findViewById(R.id.btnFavorite);
        }
    }
}
