
package com.example.cen4630app;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class RecipeAdapter
        extends RecyclerView.Adapter<RecipeAdapter.RecipeHolder> {

    private final Context context;
    private final List<Recipe> recipes;

    public RecipeAdapter(Context context, List<Recipe> recipes) {
        this.context = context;
        this.recipes = recipes;
    }

    @NonNull
    @Override
    public RecipeHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_recipe_card, parent, false);

        return new RecipeHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull RecipeHolder holder, int position) {

        Recipe recipe = recipes.get(position);

        holder.title.setText(recipe.title);
        holder.time.setText(String.valueOf(recipe.minutes));

        // Display the corresponding recipe image
        holder.image.setImageResource(
                recipe.getImageResource(context)
        );

        holder.image.setContentDescription(recipe.title);

        String difficulty;

        if (recipe.energyMax <= 4) {
            difficulty = "EASY";
        } else if (recipe.energyMin >= 7) {
            difficulty = "HARD";
        } else {
            difficulty = "MED";
        }

        holder.level.setText(difficulty);

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(
                    context, RecipeDetailActivity.class);

            intent.putExtra("RECIPE_ID", recipe.id);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return recipes.size();
    }

    static class RecipeHolder extends RecyclerView.ViewHolder {

        TextView title;
        TextView time;
        TextView level;
        ImageView image;

        RecipeHolder(@NonNull View itemView) {
            super(itemView);

            title = itemView.findViewById(R.id.tvRecipeTitle);
            time = itemView.findViewById(R.id.tvTimeValue);
            level = itemView.findViewById(R.id.tvLevelValue);
            image = itemView.findViewById(R.id.imgRecipe);
        }
    }
}
