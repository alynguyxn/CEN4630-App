package com.example.cen4630app;

public class RecipeRecommendation {

    public static int getMoodScore(String mood) {
        if (mood == null) return -1;

        switch (mood) {
            case "Great": return 10;
            case "Content": return 8;
            case "Neutral": return 6;
            case "Bad": return 4;
            case "Terrible": return 2;
            case "Angry": return 3;
            default: return -1;
        }
    }

    public static double getAverageScore(
            String mood, int energy) {

        int moodScore = getMoodScore(mood);

        if (moodScore == -1 || energy < 1 || energy > 10) {
            throw new IllegalArgumentException(
                    "Invalid mood or energy level");
        }

        return (moodScore + energy) / 2.0;
    }

    public static int getRecipeCount(
            String mood, int energy) {

        double average = getAverageScore(mood, energy);

        if (average < 4.0) return 1;
        if (average < 7.0) return 2;
        return 3;
    }
}
