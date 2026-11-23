package com.example.cen4630app;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class RecipeDisplay extends AppCompatActivity {

    private RecipeDatabase db;
    private RecyclerView recyclerView;
    private TextView scoreText;

    private final ArrayList<Recipe> selectedRecipes =
            new ArrayList<>();

    private RecipeAdapter adapter;

    private String mood;
    private int energy;
    private int recipeCount;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.recipe_display);

        findViewById(R.id.backButton)
                .setOnClickListener(v -> finish());

        recyclerView = findViewById(R.id.recyclerViewRecipes);
        scoreText = findViewById(R.id.textView2);

        mood = getIntent().getStringExtra("SELECTED_MOOD");
        energy = getIntent().getIntExtra("ENERGY_SCORE", -1);

        // Validate mood and energy
        if (RecipeRecommendation.getMoodScore(mood) == -1
                || energy < 1 || energy > 10) {

            Toast.makeText(
                    this,
                    "Invalid mood or energy level.",
                    Toast.LENGTH_SHORT
            ).show();

            finish();
            return;
        }

        double average =
                RecipeRecommendation.getAverageScore(
                        mood, energy);

        recipeCount =
                RecipeRecommendation.getRecipeCount(
                        mood, energy);

        scoreText.setText(String.format(
                Locale.getDefault(),
                "Mood: %s  |  Energy: %d/10  |  Average: %.1f",
                mood, energy, average
        ));

        db = new RecipeDatabase(this);

        recyclerView.setLayoutManager(
                new LinearLayoutManager(this));

        adapter = new RecipeAdapter(this, selectedRecipes);
        recyclerView.setAdapter(adapter);

        // Restore the same cards after rotation
        if (state != null) {
            int[] savedIds =
                    state.getIntArray("SELECTED_RECIPE_IDS");

            if (savedIds != null) {
                for (int id : savedIds) {
                    Recipe recipe = db.getRecipe(id);

                    if (recipe != null) {
                        selectedRecipes.add(recipe);
                    }
                }
            }
        }

        if (selectedRecipes.isEmpty()) {
            generateRecipes();
        } else {
            adapter.notifyDataSetChanged();
        }

        findViewById(R.id.randomizeButton)
                .setOnClickListener(v -> generateRecipes());
    }

    private void generateRecipes() {

        // Get candidates from SQLite
        List<Recipe> candidates =
                db.matching(mood, energy);

        if (candidates.isEmpty()) {
            selectedRecipes.clear();
            adapter.notifyDataSetChanged();

            Toast.makeText(
                    this,
                    "No recipes available for this selection.",
                    Toast.LENGTH_LONG
            ).show();
            return;
        }

        // Shuffle to generate a random set
        Collections.shuffle(candidates);

        int count = Math.min(
                recipeCount,
                candidates.size()
        );

        selectedRecipes.clear();

        for (int i = 0; i < count; i++) {
            Recipe recipe = candidates.get(i);
            selectedRecipes.add(recipe);

        }

        adapter.notifyDataSetChanged();

        Toast.makeText(
                this,
                count + (count == 1
                        ? " recipe found!"
                        : " recipes found!"),
                Toast.LENGTH_SHORT
        ).show();
    }


    @Override
    protected void onSaveInstanceState(Bundle out) {

        int[] ids = new int[selectedRecipes.size()];

        for (int i = 0; i < selectedRecipes.size(); i++) {
            ids[i] = selectedRecipes.get(i).id;
        }

        out.putIntArray("SELECTED_RECIPE_IDS", ids);

        super.onSaveInstanceState(out);
    }

    @Override
    protected void onDestroy() {
        if (db != null) {
            db.close();
        }

        super.onDestroy();
    }
}
