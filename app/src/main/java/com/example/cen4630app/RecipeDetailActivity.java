
package com.example.cen4630app;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class RecipeDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_recipe_detail);

        findViewById(R.id.backButton)
                .setOnClickListener(v -> finish());

        int recipeId = getIntent()
                .getIntExtra("RECIPE_ID", -1);

        RecipeDatabase db = new RecipeDatabase(this);
        Recipe recipe = db.getRecipe(recipeId);

        if (recipe == null) {
            Toast.makeText(
                    this,
                    "Recipe not found",
                    Toast.LENGTH_SHORT
            ).show();

            finish();
            return;
        }

        // Display the recipe image
        ImageView detailImage = findViewById(R.id.detailImage);

        detailImage.setImageResource(
                recipe.getImageResource(this)
        );

        detailImage.setContentDescription(recipe.title);

        // Display the recipe title
        ((TextView) findViewById(R.id.detailTitle))
                .setText(recipe.title);

        // Display recipe information
        ((TextView) findViewById(R.id.detailMeta))
                .setText(
                        recipe.mood + " • " +
                                recipe.minutes + " minutes" +
                                " • Energy " +
                                recipe.energyMin + "–" +
                                recipe.energyMax
                );

        // Display ingredients
        ((TextView) findViewById(R.id.detailIngredients))
                .setText(recipe.ingredients);

        // Display instructions
        ((TextView) findViewById(R.id.detailInstructions))
                .setText(recipe.instructions);
    }
}
