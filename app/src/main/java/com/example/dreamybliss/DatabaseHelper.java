package com.example.dreamybliss;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "DreamyBliss.db";
    private static final int DB_VERSION = 4;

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
                        "Soft vanilla sponge cake layered with fresh strawberries and sweet whipped cream.",
                        "45 minutes",
                        "2 cups flour\n1 cup sugar\n2 eggs\n1 cup milk\nFresh strawberries\nWhipped cream",
                        "1. Preheat oven to 180°C.\n2. Mix flour, sugar, eggs, and milk into smooth batter.\n3. Pour into cake tin and bake for 25-30 minutes.\n4. Cool completely and assemble with fresh strawberries and whipped cream.",
                        "https://images.unsplash.com/photo-1464349095431-e9a21285b5f3?w=800"
                },

                {
                        "Strawberry Cheesecake",
                        "Rich and creamy cheesecake set on a buttery graham biscuit crust with strawberry glaze.",
                        "60 minutes",
                        "200g digestive biscuits\n80g melted butter\n400g cream cheese\n1/2 cup sugar\n1 cup heavy cream\nStrawberry glaze",
                        "1. Crush biscuits and mix with melted butter.\n2. Press firmly into cake tin and chill.\n3. Beat cream cheese and sugar until smooth.\n4. Fold in whipped cream and spread over crust.\n5. Refrigerate for 4 hours and top with strawberry glaze.",
                        "https://images.unsplash.com/photo-1533134242443-d4fd215305ad?w=800"
                },

                {
                        "Strawberry Milkshake",
                        "Thick, creamy pink strawberry shake topped with fluffy whipped cream and cherry.",
                        "10 minutes",
                        "2 cups fresh strawberries\n2 scoops vanilla ice cream\n1 cup cold milk\n2 tbsp sugar\nWhipped cream",
                        "1. Wash and hull fresh strawberries.\n2. Add strawberries, ice cream, milk, and sugar to blender.\n3. Blend on high until thick and creamy.\n4. Pour into tall glass and top with whipped cream.",
                        "https://images.unsplash.com/photo-1572490122747-3968b75cc699?w=800"
                },

                {
                        "Pink Glazed Donuts",
                        "Fluffy golden donuts dipped in vibrant pink strawberry icing and colorful sprinkles.",
                        "50 minutes",
                        "2 cups flour\n1/4 cup sugar\n1 tbsp yeast\n1/2 cup warm milk\n1 egg\nPink strawberry glaze\nSprinkles",
                        "1. Prepare yeast dough and let rise for 1 hour.\n2. Roll dough and cut into donut rings.\n3. Fry in medium heat oil until golden brown.\n4. Dip warm donuts into pink glaze and top with sprinkles.",
                        "https://images.unsplash.com/photo-1551024709-8f23befc6f87?w=800"
                },

                {
                        "French Macarons",
                        "Delicate pastel pink almond meringue shells filled with silky vanilla buttercream.",
                        "90 minutes",
                        "1 cup almond flour\n1 cup powdered sugar\n2 egg whites\n1/4 cup caster sugar\nVanilla buttercream",
                        "1. Sift almond flour and powdered sugar twice.\n2. Whip egg whites to stiff peaks while adding caster sugar.\n3. Fold dry ingredients into meringue until shiny flow.\n4. Pipe small circles on baking sheet, rest for 30 min.\n5. Bake at 150°C for 15 min and sandwich with buttercream.",
                        "https://images.unsplash.com/photo-1569864358642-9d1684040f43?w=800"
                },

                {
                        "Chocolate Lava Cake",
                        "Warm individual chocolate cake with a rich molten chocolate center.",
                        "25 minutes",
                        "100g dark chocolate\n100g butter\n2 eggs\n1/4 cup sugar\n1/4 cup flour",
                        "1. Melt dark chocolate and butter together.\n2. Beat eggs and sugar until pale.\n3. Gently mix chocolate and flour into egg mixture.\n4. Pour into ramekins and bake at 200°C for 9-11 minutes.",
                        "https://images.unsplash.com/photo-1606313564200-e75d5e30476c?w=800"
                },

                {
                        "Vanilla Berry Cupcakes",
                        "Fluffy vanilla bean cupcakes topped with sweet pink buttercream swirl and raspberries.",
                        "35 minutes",
                        "1.5 cups flour\n1/2 cup butter\n3/4 cup sugar\n2 eggs\n1/2 cup milk\n1 tsp vanilla extract\nPink buttercream",
                        "1. Preheat oven to 180°C.\n2. Cream butter and sugar until light.\n3. Beat in eggs and vanilla extract.\n4. Fold in flour and milk alternately.\n5. Bake for 18-20 minutes and pipe with pink buttercream.",
                        "https://images.unsplash.com/photo-1486427944299-d1955d23e34d?w=800"
                },

                {
                        "Belgian Waffles with Strawberries",
                        "Crispy golden Belgian waffles topped with fresh sliced strawberries, ice cream, and maple syrup.",
                        "25 minutes",
                        "2 cups flour\n2 tbsp sugar\n2 eggs\n1.5 cups milk\n1/2 cup melted butter\nFresh strawberries\nMaple syrup",
                        "1. Whisk flour, sugar, eggs, milk, and melted butter into waffle batter.\n2. Pour into hot waffle iron and cook until golden brown.\n3. Serve warm topped with fresh strawberries, cream, and maple syrup.",
                        "https://images.unsplash.com/photo-1562376552-0d160a2f238d?w=800"
                },

                {
                        "Classic Tiramisu",
                        "Espresso-soaked ladyfinger biscuits layered with rich mascarpone cream and cocoa powder.",
                        "35 minutes",
                        "200g ladyfinger biscuits\n1 cup brewed espresso\n250g mascarpone cheese\n1 cup heavy cream\n3 tbsp sugar\nCocoa powder",
                        "1. Whip heavy cream and sugar to soft peaks.\n2. Fold mascarpone cheese gently into whipped cream.\n3. Dip ladyfingers quickly into espresso.\n4. Layer biscuits and mascarpone cream in dish.\n5. Dust generously with cocoa powder and chill for 3 hours.",
                        "https://images.unsplash.com/photo-1571877227200-a0d98ea607e9?w=800"
                },

                {
                        "Blueberry Tart",
                        "Golden buttery pastry shell filled with vanilla custard and fresh blueberries.",
                        "50 minutes",
                        "1 pre-baked tart shell\n1 cup milk\n2 egg yolks\n3 tbsp sugar\n1.5 tbsp cornflour\n1 cup fresh blueberries",
                        "1. Warm milk in saucepan.\n2. Whisk egg yolks, sugar, and cornflour in bowl.\n3. Pour warm milk into egg mixture while whisking.\n4. Cook over low heat until thick custard forms.\n5. Fill tart shell, chill, and top with fresh blueberries.",
                        "https://images.unsplash.com/photo-1519915028121-7d3463d20b13?w=800"
                },

                {
                        "Strawberry Ice Cream Sundae",
                        "Creamy strawberry ice cream scoops topped with berry drizzle and whipped cream.",
                        "15 minutes",
                        "3 scoops strawberry ice cream\n1/2 cup strawberry syrup\nWhipped cream\nSliced strawberries\nWaffle fan cookie",
                        "1. Place strawberry ice cream scoops in dessert glass.\n2. Drizzle generously with strawberry syrup.\n3. Top with whipped cream, fresh strawberries, and waffle cookie.",
                        "https://images.unsplash.com/photo-1563805042-7684c019e1cb?w=800"
                },

                {
                        "Berry Fluffy Pancakes",
                        "Tall, fluffy pancake stack topped with fresh strawberries, butter, and warm syrup.",
                        "25 minutes",
                        "2 cups flour\n2 tbsp sugar\n2 tsp baking powder\n1.5 cups milk\n2 eggs\n1/4 cup melted butter\nFresh berries",
                        "1. Whisk flour, sugar, baking powder, milk, eggs, and butter into smooth batter.\n2. Cook batter on hot buttered skillet until bubbles pop.\n3. Flip and cook until golden brown.\n4. Stack high and top with fresh berries and maple syrup.",
                        "https://images.unsplash.com/photo-1528207776546-385e71787563?w=800"
                },

                {
                        "Fudgy Brownies",
                        "Decadent dark chocolate brownies with dense fudgy center and shiny crinkly top.",
                        "40 minutes",
                        "150g dark chocolate\n100g butter\n3/4 cup sugar\n2 eggs\n1/2 cup flour\n1/4 cup cocoa powder",
                        "1. Melt dark chocolate and butter together.\n2. Whisk eggs and sugar until pale and glossy.\n3. Mix melted chocolate into egg mixture.\n4. Gently fold in flour and cocoa powder.\n5. Bake at 175°C for 24 minutes.",
                        "https://images.unsplash.com/photo-1515037893149-de7f840978e2?w=800"
                },

                {
                        "Cinnamon Rolls",
                        "Soft, fluffy cinnamon swirl rolls smothered in warm sweet vanilla glaze.",
                        "100 minutes",
                        "3 cups flour\n2 tsp instant yeast\n1 cup warm milk\n1/3 cup melted butter\n1/2 cup brown sugar\n2 tbsp ground cinnamon\nVanilla glaze",
                        "1. Mix flour, yeast, warm milk, and butter into soft dough.\n2. Knead for 8 minutes and let rise for 1 hour.\n3. Roll out dough, spread butter, brown sugar, and cinnamon.\n4. Roll into log, slice into rolls, and place in pan.\n5. Bake at 180°C for 22 minutes and drizzle with vanilla glaze.",
                        "https://images.unsplash.com/photo-1509365465985-25d11c17e812?w=800"
                },

                {
                        "Strawberry Mousse",
                        "Light, airy pink strawberry mousse served in elegant dessert glasses.",
                        "20 minutes",
                        "1 cup fresh strawberries\n2 tbsp sugar\n1 tbsp lemon juice\n1 cup heavy whipping cream",
                        "1. Puree fresh strawberries with sugar and lemon juice.\n2. Whip heavy cream to firm peaks.\n3. Gently fold strawberry puree into whipped cream.\n4. Spoon into dessert glasses and chill for 2 hours.",
                        "https://images.unsplash.com/photo-1488477181946-6428a0291777?w=800"
                },

                {
                        "Raspberry Panna Cotta",
                        "Silky Italian vanilla cream dessert topped with fresh raspberry coulis.",
                        "30 minutes",
                        "1.5 cups heavy cream\n1/2 cup milk\n1/4 cup sugar\n1.5 tsp gelatin powder\n1 cup raspberries",
                        "1. Bloom gelatin in cold milk for 5 minutes.\n2. Heat cream and sugar until warm, then stir in gelatin.\n3. Pour into ramekins and refrigerate for 4 hours.\n4. Simmer raspberries with sugar, strain, and pour over panna cotta.",
                        "https://images.unsplash.com/photo-1541781774459-bb2af2f05b55?w=800"
                },

                {
                        "Red Velvet Layer Cake",
                        "Moist crimson red velvet cake layers paired with tangy cream cheese frosting.",
                        "70 minutes",
                        "2.5 cups flour\n1.5 cups sugar\n1 cup buttermilk\n2 eggs\n1/2 cup butter\nRed food color\nCream cheese frosting",
                        "1. Whisk butter, sugar, eggs, and red food color.\n2. Alternate adding flour and buttermilk.\n3. Divide into cake pans and bake at 175°C for 28 minutes.\n4. Cool completely and layer with cream cheese frosting.",
                        "https://images.unsplash.com/photo-1586788680404-32824828d40a?w=800"
                },

                {
                        "Pistachio Rose Eclairs",
                        "Choux pastry filled with pistachio pastry cream and pink rose glaze.",
                        "75 minutes",
                        "1/2 cup water\n4 tbsp butter\n1/2 cup flour\n2 eggs\nPistachio cream\nRose water glaze",
                        "1. Boil water and butter, stir in flour until dough forms.\n2. Cool slightly and beat in eggs one at a time.\n3. Pipe 10cm logs onto pan and bake at 200°C for 25 minutes.\n4. Fill cooled eclairs with pistachio cream and dip in rose glaze.",
                        "https://images.unsplash.com/photo-1612203985729-70726954388c?w=800"
                },

                {
                        "Boba Strawberry Bubble Tea",
                        "Refreshing pink strawberry milk tea loaded with chewy black tapioca boba pearls.",
                        "15 minutes",
                        "1/2 cup boba pearls\n1 cup black tea\n1/2 cup milk\n3 tbsp strawberry syrup\nIce cubes",
                        "1. Cook boba pearls in boiling water for 10 minutes until chewy.\n2. Strain and coat boba with 1 tbsp sugar.\n3. Shake cold brewed tea, milk, strawberry syrup, and ice in shaker.\n4. Pour over boba pearls in glass with wide straw.",
                        "https://images.unsplash.com/photo-1558857563-b371033873b8?w=800"
                },

                {
                        "Chocolate Truffle Cake",
                        "Ultra-rich dark chocolate sponge cake covered completely in glossy dark chocolate ganache.",
                        "80 minutes",
                        "2 cups flour\n2 cups sugar\n3/4 cup cocoa powder\n2 eggs\n1 cup coffee\n200g dark chocolate ganache",
                        "1. Whisk dry ingredients in bowl.\n2. Add eggs, oil, milk, and hot brewed coffee.\n3. Bake in two 8-inch tins at 175°C for 30 minutes.\n4. Cool and cover completely in thick dark chocolate ganache.",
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
