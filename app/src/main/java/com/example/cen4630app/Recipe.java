package com.example.cen4630app;
import android.content.Context;
import java.util.Locale;
public class Recipe {

    public final int id;
    public final int energyMin;
    public final int energyMax;
    public final int minutes;

    public final String title;
    public final String mood;
    public final String ingredients;
    public final String instructions;

    public Recipe(
            int id,
            String title,
            String mood,
            int energyMin,
            int energyMax,
            int minutes,
            String ingredients,
            String instructions) {

        this.id = id;
        this.title = title;
        this.mood = mood;
        this.energyMin = energyMin;
        this.energyMax = energyMax;
        this.minutes = minutes;
        this.ingredients = ingredients;
        this.instructions = instructions;
    }
    public int getImageResource(Context context) {

        String imageName = title
                .toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9]+", "_");

        int imageId = context.getResources().getIdentifier(
                imageName,
                "drawable",
                context.getPackageName()
        );

        return imageId != 0
                ? imageId
                : android.R.drawable.ic_menu_gallery;
    }
}
