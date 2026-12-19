package com.example.dreamybliss;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "DreamyBliss.db";
    private static final int DB_VERSION = 2;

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
                        "Soft vanilla sponge topped with fresh strawberries and sweet whipped cream.",
                        "45 minutes",
                        "2 cups flour\n1 cup sugar\n2 eggs\n1 cup milk\nFresh strawberries\nWhipped cream",
                        "1. Preheat oven to 180°C.\n2. Mix flour, sugar, eggs, and milk.\n3. Pour into a cake tin.\n4. Bake for 25-30 minutes.\n5. Cool and assemble with fresh strawberries and whipped cream.",
                        "https://images.unsplash.com/photo-1464349095431-e9a21285b5f3?w=800"
                },

                {
                        "Strawberry Cheesecake",
                        "Rich and creamy cheesecake set on a buttery graham biscuit crust.",
                        "60 minutes",
                        "200g digestive biscuits\n80g melted butter\n400g cream cheese\nHalf cup sugar\n1 cup heavy cream\nStrawberry topping",
                        "1. Crush biscuits and mix with melted butter.\n2. Press firmly into a cake tin.\n3. Beat cream cheese and sugar until smooth.\n4. Fold in whipped heavy cream.\n5. Spread over crust and refrigerate for 4 hours.\n6. Top with strawberries before serving.",
                        "https://images.unsplash.com/photo-1533134242443-d4fd215305ad?w=800"
                },

                {
                        "Chocolate Lava Cake",
                        "Warm individual chocolate cake with a molten chocolate center.",
                        "25 minutes",
                        "100g dark chocolate\n100g butter\n2 eggs\n1/4 cup sugar\n1/4 cup flour",
                        "1. Melt chocolate and butter together.\n2. Beat eggs and sugar until pale.\n3. Gently mix chocolate and flour into eggs.\n4. Pour into buttered ramekins.\n5. Bake at 200°C for 9 to 11 minutes.",
                        "https://images.unsplash.com/photo-1606313564200-e75d5e30476c?w=800"
                },

                {
                        "French Macarons",
                        "Delicate almond meringue cookies with silky vanilla buttercream filling.",
                        "90 minutes",
                        "1 cup almond flour\n1 cup powdered sugar\n2 egg whites\n1/4 cup caster sugar\nVanilla buttercream",
                        "1. Sift almond flour and powdered sugar twice.\n2. Whip egg whites to stiff peaks while adding caster sugar.\n3. Fold dry ingredients into meringue until shiny flow.\n4. Pipe circles onto baking tray and rest for 30 min.\n5. Bake at 150°C for 15 min and sandwich with buttercream.",
                        "https://images.unsplash.com/photo-1569864358642-9d1684040f43?w=800"
                },

                {
                        "Classic Tiramisu",
                        "Espresso-soaked ladyfingers layered with rich mascarpone cream.",
                        "35 minutes",
                        "200g ladyfinger biscuits\n1 cup brewed espresso\n250g mascarpone cheese\n1 cup heavy cream\n3 tbsp sugar\nCocoa powder",
                        "1. Whip cream and sugar to soft peaks.\n2. Fold mascarpone gently into cream.\n3. Dip ladyfingers quickly in espresso.\n4. Layer biscuits and mascarpone cream in a dish.\n5. Dust generously with cocoa powder and chill for 3 hours.",
                        "https://images.unsplash.com/photo-1571877227200-a0d98ea607e9?w=800"
                },

                {
                        "Vanilla Cupcakes",
                        "Fluffy vanilla bean cupcakes topped with sweet swirl buttercream.",
                        "35 minutes",
                        "1.5 cups flour\n1/2 cup butter\n3/4 cup sugar\n2 eggs\n1/2 cup milk\n1 tsp vanilla extract",
                        "1. Preheat oven to 180°C.\n2. Cream butter and sugar until light.\n3. Add eggs and vanilla extract.\n4. Fold in flour and milk alternately.\n5. Bake for 18-20 minutes and frost with buttercream.",
                        "https://images.unsplash.com/photo-1486427944299-d1955d23e34d?w=800"
                },

                {
                        "Blueberry Tart",
                        "Golden buttery tart shell filled with custard and fresh blueberries.",
                        "50 minutes",
                        "Pre-baked tart shell\n1 cup milk\n2 egg yolks\n3 tbsp sugar\n1.5 tbsp cornflour\n1 cup fresh blueberries",
                        "1. Warm milk in a saucepan.\n2. Whisk egg yolks, sugar, and cornflour in a bowl.\n3. Pour warm milk into egg mixture while whisking.\n4. Return to heat and stir until thick custard forms.\n5. Fill tart shell, chill, and top with fresh blueberries.",
                        "https://images.unsplash.com/photo-1519915028121-7d3463d20b13?w=800"
                },

                {
                        "Cinnamon Rolls",
                        "Soft, fluffy dough rolled with butter, brown sugar, cinnamon, and vanilla glaze.",
                        "100 minutes",
                        "3 cups flour\n2 tsp instant yeast\n1 cup warm milk\n1/3 cup melted butter\n1/2 cup brown sugar\n2 tbsp ground cinnamon",
                        "1. Mix flour, yeast, warm milk, and butter into a soft dough.\n2. Knead for 8 minutes and let rise for 1 hour.\n3. Roll out dough, spread butter, brown sugar, and cinnamon.\n4. Roll into a log, slice into rolls, and place in pan.\n5. Bake at 180°C for 22 minutes and drizzle with glaze.",
                        "https://images.unsplash.com/photo-1509365465985-25d11c17e812?w=800"
                },

                {
                        "Fudgy Brownies",
                        "Decadent dark chocolate brownies with shiny crinkly tops.",
                        "40 minutes",
                        "150g dark chocolate\n100g butter\n3/4 cup sugar\n2 eggs\n1/2 cup flour\n1/4 cup cocoa powder",
                        "1. Melt dark chocolate and butter together.\n2. Whisk eggs and sugar until glossy.\n3. Mix melted chocolate into eggs.\n4. Gently fold in flour and cocoa powder.\n5. Bake at 175°C for 24 minutes.",
                        "https://images.unsplash.com/photo-1515037893149-de7f840978e2?w=800"
                },

                {
                        "Strawberry Mousse",
                        "Silky, light strawberry mousse served in elegant dessert glasses.",
                        "20 minutes",
                        "1 cup fresh strawberries\n2 tbsp sugar\n1 tbsp lemon juice\n1 cup heavy whipping cream",
                        "1. Puree strawberries with sugar and lemon juice.\n2. Whip heavy cream to firm peaks.\n3. Gently fold strawberry puree into whipped cream.\n4. Spoon into dessert glasses.\n5. Refrigerate for at least 2 hours before serving.",
                        "https://images.unsplash.com/photo-1488477181946-6428a0291777?w=800"
                },

                {
                        "Raspberry Panna Cotta",
                        "Silky Italian vanilla cream dessert topped with fresh raspberry coulis.",
                        "30 minutes",
                        "1.5 cups heavy cream\n1/2 cup milk\n1/4 cup sugar\n1.5 tsp gelatin powder\n1 cup raspberries",
                        "1. Bloom gelatin in cold milk for 5 minutes.\n2. Heat cream and sugar until warm, then stir in gelatin.\n3. Pour into ramekins and refrigerate for 4 hours.\n4. Simmer raspberries with 1 tbsp sugar, strain, and pour over panna cotta.",
                        "https://images.unsplash.com/photo-1541781774459-bb2af2f05b55?w=800"
                },

                {
                        "Mango Passionfruit Cheesecake",
                        "Tropical cheesecake infused with mango puree and passionfruit drizzle.",
                        "65 minutes",
                        "200g graham crackers\n80g butter\n400g cream cheese\n1 cup mango puree\n2 passionfruits",
                        "1. Mix crushed crackers and butter, press into pan.\n2. Beat cream cheese, sugar, and mango puree.\n3. Pour onto crust and bake at 160°C for 50 minutes.\n4. Chill overnight and top with fresh passionfruit seeds.",
                        "https://images.unsplash.com/photo-1528975604071-b4dc52a2d18c?w=800"
                },

                {
                        "Red Velvet Layer Cake",
                        "Moist red velvet cake layers paired with tangy cream cheese frosting.",
                        "70 minutes",
                        "2.5 cups flour\n1.5 cups sugar\n1 cup buttermilk\n2 eggs\n1/2 cup butter\nRed food color\nCream cheese frosting",
                        "1. Whisk butter, sugar, eggs, and red food color.\n2. Alternate adding flour and buttermilk.\n3. Divide into cake pans and bake at 175°C for 28 minutes.\n4. Cool completely and layer with rich cream cheese frosting.",
                        "https://images.unsplash.com/photo-1586788680404-32824828d40a?w=800"
                },

                {
                        "Pistachio Rose Eclairs",
                        "Chux pastry filled with pistachio pastry cream and pink rose icing.",
                        "75 minutes",
                        "1/2 cup water\n4 tbsp butter\n1/2 cup flour\n2 eggs\nPistachio cream\nRose water glaze",
                        "1. Boil water and butter, stir in flour until dough forms.\n2. Cool slightly and beat in eggs one at a time.\n3. Pipe 10cm logs onto pan and bake at 200°C for 25 minutes.\n4. Fill cooled eclairs with pistachio cream and dip in rose glaze.",
                        "https://images.unsplash.com/photo-1612203985729-70726954388c?w=800"
                },

                {
                        "Caramel Apple Pie",
                        "Flaky double pie crust packed with spiced cinnamon apples and caramel sauce.",
                        "85 minutes",
                        "2 pie crusts\n6 Granny Smith apples\n3/4 cup sugar\n1 tbsp cinnamon\n1/2 cup salted caramel sauce",
                        "1. Peel and slice apples, mix with sugar, cinnamon, and flour.\n2. Line pie dish with bottom crust and fill with apple mixture.\n3. Drizzle generously with caramel sauce and place top crust.\n4. Bake at 190°C for 50 minutes until golden and bubbly.",
                        "https://images.unsplash.com/photo-1535920527002-b35e96722eb9?w=800"
                },

                {
                        "Matcha Green Tea Tart",
                        "Crisp sweet tart shell filled with velvety Japanese matcha ganache.",
                        "45 minutes",
                        "1 tart shell\n150g white chocolate\n1/2 cup heavy cream\n2 tbsp culinary matcha powder",
                        "1. Heat heavy cream until steaming.\n2. Pour over white chocolate and whisk until smooth.\n3. Sift in matcha powder and stir until vibrant green.\n4. Pour ganache into baked tart shell and chill for 2 hours.",
                        "https://images.unsplash.com/photo-1536256263959-770b48d82b0a?w=800"
                },

                {
                        "Classic Crème Brûlée",
                        "Rich vanilla custard topped with a brittle layer of caramelized sugar.",
                        "50 minutes",
                        "2 cups heavy cream\n1 vanilla bean\n5 egg yolks\n1/3 cup sugar\n4 tbsp superfine sugar",
                        "1. Heat cream with vanilla bean pod.\n2. Whisk egg yolks and sugar until pale.\n3. Slowly pour cream into eggs while whisking.\n4. Pour into ramekins and bake in water bath at 150°C for 35 min.\n5. Chill, sprinkle sugar on top, and torch until caramelized.",
                        "https://images.unsplash.com/photo-1470124182917-cc6e71b22ecc?w=800"
                },

                {
                        "Warm Peach Cobbler",
                        "Sweet juicy peaches baked under a tender golden biscuit topping.",
                        "55 minutes",
                        "4 cups sliced peaches\n1/2 cup sugar\n1 cup flour\n1 tsp baking powder\n1/3 cup milk\n1/4 cup melted butter",
                        "1. Toss peaches with sugar and 1 tbsp flour, place in baking dish.\n2. Mix remaining flour, sugar, baking powder, milk, and butter into batter.\n3. Drop spoonfuls of batter over peaches.\n4. Bake at 180°C for 40 minutes until golden brown.",
                        "https://images.unsplash.com/photo-1621236378699-8597faf6a176?w=800"
                },

                {
                        "Lemon Meringue Pie",
                        "Tangy lemon curd pie topped with fluffy toasted meringue peaks.",
                        "65 minutes",
                        "1 pie shell\n1 cup sugar\n1/4 cup cornflour\n1/2 cup lemon juice\n3 egg yolks\n3 egg whites",
                        "1. Cook sugar, cornflour, water, lemon juice, and egg yolks until thick.\n2. Pour tangy lemon filling into baked pie shell.\n3. Whip egg whites with 6 tbsp sugar to stiff meringue peaks.\n4. Spread meringue over pie and bake at 175°C for 12 minutes.",
                        "https://images.unsplash.com/photo-1519869325930-281384150729?w=800"
                },

                {
                        "Chocolate Truffle Cake",
                        "Ultra-rich dark chocolate sponge layered with smooth chocolate ganache.",
                        "80 minutes",
                        "2 cups flour\n2 cups sugar\n3/4 cup cocoa powder\n2 eggs\n1 cup coffee\n200g dark chocolate ganache",
                        "1. Whisk dry ingredients in a bowl.\n2. Add eggs, oil, milk, and hot brewed coffee.\n3. Bake in two 8-inch tins at 175°C for 30 minutes.\n4. Cool and cover completely in thick dark chocolate ganache.",
                        "https://images.unsplash.com/photo-1578985545062-69928b1d9587?w=800"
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
