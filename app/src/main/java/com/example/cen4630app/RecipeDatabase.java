
package com.example.cen4630app;

import android.content.Context;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class RecipeDatabase extends SQLiteOpenHelper {

    private static final String NAME = "mood_recipes.db";
    private static final int VERSION = 1;

    public RecipeDatabase(Context context) {
        super(context, NAME, null, VERSION);
    }

    // Create the database and insert starter recipes
    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL(
                "CREATE TABLE recipes (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "title TEXT NOT NULL, " +
                        "mood TEXT NOT NULL, " +
                        "energy_min INTEGER NOT NULL, " +
                        "energy_max INTEGER NOT NULL, " +
                        "minutes INTEGER NOT NULL, " +
                        "ingredients TEXT NOT NULL, " +
                        "instructions TEXT NOT NULL)"
        );


        // Mood, title, min energy, max energy,
        // minutes, ingredients, instructions
        String[][] samples = {

                {"Great", "Homemade Pizza", "7", "10", "50",
                        "Pizza dough\nTomato sauce\nMozzarella\nBell peppers",
                        "Preheat oven to 450°F.\nSpread sauce on dough.\nAdd cheese and toppings.\nBake for 12–16 minutes until golden."},

                {"Great", "Rainbow Veggie Tacos", "4", "8", "25",
                        "Tortillas\nBlack beans\nBell peppers\nAvocado\nLime",
                        "Warm beans and tortillas.\nSlice vegetables.\nFill tortillas and top with avocado and lime."},

                {"Great", "Berry Yogurt Parfait", "1", "4", "5",
                        "Greek yogurt\nMixed berries\nGranola\nHoney",
                        "Layer yogurt, berries, and granola.\nDrizzle with honey and serve."},

                {"Content", "Chicken Stir-Fry", "5", "10", "30",
                        "Chicken breast\nBroccoli\nCarrots\nSoy sauce\nRice",
                        "Cook rice.\nCook diced chicken thoroughly to 165°F.\nAdd vegetables and stir-fry until tender.\nAdd soy sauce and serve over rice."},

                {"Content", "Avocado Toast", "1", "5", "10",
                        "Bread\nAvocado\nLemon\nSalt",
                        "Toast bread.\nMash avocado with lemon and salt.\nSpread on toast."},

                {"Content", "Pesto Pasta", "4", "8", "20",
                        "Pasta\nBasil pesto\nCherry tomatoes\nParmesan",
                        "Boil pasta according to package.\nDrain and toss with pesto.\nTop with halved tomatoes and parmesan."},

                {"Neutral", "Grilled Cheese", "1", "5", "10",
                        "Bread\nCheddar cheese\nButter",
                        "Butter bread.\nPlace cheese between slices.\nCook in a skillet over medium-low heat until both sides are golden and cheese melts."},

                {"Neutral", "Egg Fried Rice", "4", "8", "20",
                        "Cooked rice\nEggs\nFrozen peas\nSoy sauce",
                        "Scramble eggs until cooked.\nAdd rice and peas; heat thoroughly.\nSeason with soy sauce."},

                {"Neutral", "Cucumber Sandwich", "1", "4", "8",
                        "Bread\nCucumber\nCream cheese",
                        "Spread cream cheese on bread.\nAdd thin cucumber slices and close sandwich."},

                {"Bad", "Tomato Soup", "1", "5", "15",
                        "Canned tomato soup\nMilk or water\nCrackers",
                        "Heat soup with milk or water according to package instructions.\nStir and serve with crackers."},

                {"Bad", "Baked Potato Bowl", "4", "8", "45",
                        "Potato\nCheese\nBroccoli\nSour cream",
                        "Prick potato with a fork.\nBake at 425°F until tender, about 40–50 minutes.\nSteam broccoli and add toppings."},

                {"Bad", "Banana Oatmeal", "1", "4", "8",
                        "Rolled oats\nMilk\nBanana\nCinnamon",
                        "Cook oats with milk according to package.\nTop with banana and cinnamon."},

                {"Terrible", "Peanut Butter Banana Sandwich", "1", "4", "5",
                        "Bread\nPeanut butter\nBanana",
                        "Spread peanut butter on bread.\nAdd sliced banana and close sandwich.\nCheck for peanut allergies before preparing."},

                {"Terrible", "Microwave Oatmeal", "1", "5", "5",
                        "Instant oats\nMilk or water\nHoney",
                        "Combine oats and liquid in a microwave-safe bowl.\nMicrowave following package directions.\nStir and add honey."},

                {"Terrible", "Quick Hummus Wrap", "2", "7", "8",
                        "Tortilla\nHummus\nSpinach\nShredded carrots",
                        "Spread hummus on tortilla.\nAdd spinach and carrots.\nRoll tightly and slice."},

                {"Angry", "Mac and Cheese", "2", "6", "15",
                        "Macaroni\nCheddar\nMilk\nButter",
                        "Boil macaroni until tender.\nDrain and stir in cheese, milk, and butter over low heat until creamy."},

                {"Angry", "Spicy Bean Quesadilla", "4", "9", "15",
                        "Tortilla\nBlack beans\nCheese\nSalsa",
                        "Spread beans and cheese over tortilla.\nFold and toast in skillet until cheese melts.\nServe with salsa."},

                {"Angry", "Crunchy Apple Snack", "1", "4", "5",
                        "Apple\nSunflower seed butter\nCinnamon",
                        "Slice apple.\nServe with sunflower seed butter and cinnamon."}
        };

        // Insert all starter recipes
        for (String[] r : samples) {

            ContentValues values = new ContentValues();

            values.put("mood", r[0]);
            values.put("title", r[1]);
            values.put("energy_min",
                    Integer.parseInt(r[2]));
            values.put("energy_max",
                    Integer.parseInt(r[3]));
            values.put("minutes",
                    Integer.parseInt(r[4]));
            values.put("ingredients", r[5]);
            values.put("instructions", r[6]);

            db.insertOrThrow("recipes", null, values);
        }
    }

    @Override
    public void onUpgrade(
            SQLiteDatabase db,
            int oldVersion,
            int newVersion) {

        // Add migrations here when changing the schema.
    }

    // Convert a database row into a Recipe object
    private Recipe read(Cursor c) {

        return new Recipe(
                c.getInt(0),
                c.getString(1),
                c.getString(2),
                c.getInt(3),
                c.getInt(4),
                c.getInt(5),
                c.getString(6),
                c.getString(7)
        );
    }

    // Find recipes based on mood and energy
    public List<Recipe> matching(
            String mood,
            int energy) {

        List<Recipe> list = new ArrayList<>();

        if (mood == null || energy < 1 || energy > 10) {
            return list;
        }

        // Get recipes for the selected mood.
        // Order by how closely their energy range
        // matches the user's energy level.
        String sql =
                "SELECT id,title,mood,energy_min,energy_max," +
                        "minutes,ingredients,instructions " +
                        "FROM recipes WHERE mood=? " +
                        "ORDER BY CASE " +
                        "WHEN ? < energy_min THEN energy_min - ? " +
                        "WHEN ? > energy_max THEN ? - energy_max " +
                        "ELSE 0 END ASC";

        String energyString = String.valueOf(energy);

        String[] args = {
                mood,
                energyString,
                energyString,
                energyString,
                energyString
        };

        try (Cursor cursor =
                     getReadableDatabase().rawQuery(sql, args)) {

            while (cursor.moveToNext()) {
                list.add(read(cursor));
            }
        }

        return list;
    }

    // Retrieve one recipe by its ID
    public Recipe getRecipe(int id) {

        String sql =
                "SELECT id,title,mood,energy_min,energy_max," +
                        "minutes,ingredients,instructions " +
                        "FROM recipes WHERE id=?";

        try (Cursor cursor =
                     getReadableDatabase().rawQuery(
                             sql,
                             new String[]{String.valueOf(id)})) {

            if (cursor.moveToFirst()) {
                return read(cursor);
            }
        }

        return null;
    }
}