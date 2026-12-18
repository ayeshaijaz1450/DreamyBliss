
package com.example.dreamybliss;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "DreamyBliss.db";
    private static final int DB_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL("CREATE TABLE desserts (" +
                "id INTEGER PRIMARY KEY, " +
                "name TEXT, " +
                "description TEXT, " +
                "time TEXT, " +
                "ingredients TEXT, " +
                "steps TEXT, " +
                "image TEXT)");

        db.execSQL("CREATE TABLE favorites (" +
                "dessert_id INTEGER PRIMARY KEY)");

        String[][] recipes = {

                {
                        "Strawberry Shortcake",
                        "Soft vanilla sponge with strawberries and whipped cream.",
                        "45 minutes",
                        "2 cups flour\n1 cup sugar\n2 eggs\n1 cup milk\nStrawberries\nWhipped cream",
                        "1. Preheat oven to 180°C.\n2. Mix flour, sugar, eggs and milk.\n3. Pour into a cake tin.\n4. Bake for 25-30 minutes.\n5. Cool and decorate with strawberries and cream.",
                        "https://images.unsplash.com/photo-1464349095431-e9a21285b5f3?w=800"
                },

                {
                        "Strawberry Cheesecake",
                        "Creamy cheesecake with a buttery biscuit base.",
                        "60 minutes",
                        "200g biscuits\n80g butter\n400g cream cheese\nHalf cup sugar\n1 cup cream\nStrawberries",
                        "1. Crush biscuits and mix with butter.\n2. Press into a cake tin.\n3. Beat cream cheese and sugar.\n4. Fold in whipped cream.\n5. Spread over base and refrigerate.\n6. Decorate with strawberries.",
                        "https://images.unsplash.com/photo-1533134242443-d4fd215305ad?w=800"
                },

                {
                        "Chocolate Lava Cake",
                        "Warm chocolate cake with a gooey centre.",
                        "25 minutes",
                        "100g chocolate\n100g butter\n2 eggs\nQuarter cup sugar\nQuarter cup flour",
                        "1. Melt chocolate and butter.\n2. Beat eggs and sugar.\n3. Mix everything together.\n4. Pour into ramekins.\n5. Bake at 200°C for 9-11 minutes.",
                        "https://images.unsplash.com/photo-1606313564200-e75d5e30476c?w=800"
                },

                {
                        "French Macarons",
                        "Delicate almond cookies with creamy filling.",
                        "90 minutes",
                        "1 cup almond flour\n1 cup icing sugar\n2 egg whites\nQuarter cup caster sugar\nButtercream",
                        "1. Sift almond flour and icing sugar.\n2. Whip egg whites and sugar.\n3. Fold ingredients together.\n4. Pipe small circles.\n5. Rest and bake at 150°C for 14-16 minutes.\n6. Fill with buttercream.",
                        "https://images.unsplash.com/photo-1569864358642-9d1684040f43?w=800"
                },

                {
                        "Classic Tiramisu",
                        "Coffee soaked sponge with mascarpone cream.",
                        "35 minutes",
                        "Ladyfinger biscuits\n1 cup coffee\n250g mascarpone\n1 cup cream\n3 tbsp sugar\nCocoa powder",
                        "1. Whip cream and sugar.\n2. Fold in mascarpone.\n3. Dip biscuits in coffee.\n4. Make layers of biscuits and cream.\n5. Dust with cocoa and chill.",
                        "https://images.unsplash.com/photo-1571877227200-a0d98ea607e9?w=800"
                },

                {
                        "Vanilla Cupcakes",
                        "Fluffy vanilla cupcakes with pink buttercream.",
                        "35 minutes",
                        "1.5 cups flour\nHalf cup butter\n3/4 cup sugar\n2 eggs\nHalf cup milk\nVanilla extract",
                        "1. Preheat oven to 180°C.\n2. Cream butter and sugar.\n3. Add eggs and vanilla.\n4. Fold in flour and milk.\n5. Bake for 18-20 minutes.\n6. Decorate with buttercream.",
                        "https://images.unsplash.com/photo-1486427944299-d1955d23e34d?w=800"
                },

                {
                        "Blueberry Tart",
                        "Buttery tart filled with vanilla cream and blueberries.",
                        "50 minutes",
                        "Tart shell\n1 cup milk\n2 egg yolks\n3 tbsp sugar\nCornflour\nBlueberries",
                        "1. Bake the tart shell.\n2. Warm the milk.\n3. Mix egg yolks, sugar and cornflour.\n4. Add warm milk and cook until thick.\n5. Fill the tart and decorate with blueberries.",
                        "https://images.unsplash.com/photo-1519915028121-7d3463d20b13?w=800"
                },

                {
                        "Cinnamon Rolls",
                        "Soft cinnamon swirls with vanilla glaze.",
                        "100 minutes",
                        "3 cups flour\n2 tsp yeast\n1 cup warm milk\nButter\nCinnamon\nBrown sugar",
                        "1. Mix flour, yeast and warm milk.\n2. Knead into dough.\n3. Let rise until doubled.\n4. Roll out and spread butter and cinnamon sugar.\n5. Roll, slice and bake at 180°C for 20-25 minutes.",
                        "https://images.unsplash.com/photo-1509365465985-25d11c17e812?w=800"
                },

                {
                        "Fudgy Brownies",
                        "Rich chocolate brownies with a soft centre.",
                        "40 minutes",
                        "150g dark chocolate\n100g butter\n3/4 cup sugar\n2 eggs\nHalf cup flour\nCocoa powder",
                        "1. Melt chocolate and butter.\n2. Whisk eggs and sugar.\n3. Add chocolate mixture.\n4. Fold in flour and cocoa.\n5. Bake at 175°C for 22-28 minutes.",
                        "https://images.unsplash.com/photo-1606313564200-e75d5e30476c?w=800"
                },

                {
                        "Strawberry Mousse",
                        "Light and airy strawberry dessert.",
                        "20 minutes + chilling",
                        "1 cup strawberries\n2 tbsp sugar\nLemon juice\n1 cup whipping cream",
                        "1. Blend strawberries with sugar and lemon juice.\n2. Whip cream until soft peaks form.\n3. Fold strawberry puree into cream.\n4. Pour into serving glasses.\n5. Refrigerate for 2-3 hours.",
                        "https://images.unsplash.com/photo-1488477181946-6428a0291777?w=800"
                }
        };

        for (int i = 0; i < recipes.length; i++) {

            ContentValues values = new ContentValues();

            values.put("id", i + 1);
            values.put("name", recipes[i][0]);
            values.put("description", recipes[i][1]);
            values.put("time", recipes[i][2]);
            values.put("ingredients", recipes[i][3]);
            values.put("steps", recipes[i][4]);
            values.put("image", recipes[i][5]);

            db.insert("desserts", null, values);
        }
    }

    public ArrayList<Dessert> getDesserts(
            String query, boolean favoritesOnly) {

        ArrayList<Dessert> list = new ArrayList<>();

        SQLiteDatabase db = getReadableDatabase();

        String sql = "SELECT d.* FROM desserts d " +
                (favoritesOnly
                        ? "INNER JOIN favorites f ON d.id = f.dessert_id "
                        : "") +
                "WHERE (d.name LIKE ? OR d.description LIKE ?) " +
                "ORDER BY d.id";

        try (Cursor cursor = db.rawQuery(
                sql,
                new String[]{
                        "%" + query + "%",
                        "%" + query + "%"
                })) {

            while (cursor.moveToNext()) {

                list.add(new Dessert(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getString(4),
                        cursor.getString(5),
                        cursor.getString(6)
                ));
            }
        }

        return list;
    }

    public Dessert getDessert(int id) {

        Dessert dessert = null;

        try (Cursor cursor = getReadableDatabase().rawQuery(
                "SELECT * FROM desserts WHERE id=?",
                new String[]{String.valueOf(id)})) {

            if (cursor.moveToFirst()) {

                dessert = new Dessert(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getString(4),
                        cursor.getString(5),
                        cursor.getString(6)
                );
            }
        }

        return dessert;
    }

    public boolean isFavorite(int id) {

        try (Cursor cursor = getReadableDatabase().rawQuery(
                "SELECT 1 FROM favorites WHERE dessert_id=?",
                new String[]{String.valueOf(id)})) {

            return cursor.moveToFirst();
        }
    }

    public void toggleFavorite(int id) {

        SQLiteDatabase db = getWritableDatabase();

        if (isFavorite(id)) {

            db.delete(
                    "favorites",
                    "dessert_id=?",
                    new String[]{String.valueOf(id)}
            );

        } else {

            ContentValues values = new ContentValues();
            values.put("dessert_id", id);

            db.insert("favorites", null, values);
        }
    }

    @Override
    public void onUpgrade(
            SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS favorites");
        db.execSQL("DROP TABLE IF EXISTS desserts");

        onCreate(db);
    }
}
