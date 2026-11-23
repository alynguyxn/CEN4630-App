
package com.example.cen4630app;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class MainActivity extends AppCompatActivity {

    private SeekBar seekBar;
    private EditText nameInput;
    private TextView greeting;

    private String selectedMood;
    private CardView selectedCard;
    private SharedPreferences preferences;

    private final int[] moodIds = {
            R.id.greatEmoji,
            R.id.contentEmoji,
            R.id.neutralEmoji,
            R.id.badEmoji,
            R.id.terribleEmoji,
            R.id.angryEmoji
    };

    private final String[] moods = {
            "Great",
            "Content",
            "Neutral",
            "Bad",
            "Terrible",
            "Angry"
    };

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_main);

        // Initialize preferences
        preferences = getSharedPreferences(
                "RecipeAppPrefs",
                MODE_PRIVATE
        );

        // Initialize UI components
        seekBar = findViewById(R.id.seekBar);
        nameInput = findViewById(R.id.nameInput);
        greeting = findViewById(R.id.greetingText);
        Button ready = findViewById(R.id.readyButton);

        // Retrieve saved user information
        int energy = preferences.getInt(
                "ENERGY_SCORE", 5
        );

        String mood = preferences.getString(
                "SELECTED_MOOD", null
        );

        String name = preferences.getString(
                "USER_NAME", ""
        );

        // Restore values after screen rotation
        if (state != null) {
            energy = state.getInt(
                    "ENERGY_SCORE", energy
            );

            mood = state.getString(
                    "SELECTED_MOOD", mood
            );

            name = state.getString(
                    "USER_NAME", name
            );
        }

        // Restore name
        nameInput.setText(name);
        updateGreeting(name);

        // Update greeting when name changes
        nameInput.addTextChangedListener(
                new TextWatcher() {

                    @Override
                    public void beforeTextChanged(
                            CharSequence s,
                            int start,
                            int count,
                            int after) {
                    }

                    @Override
                    public void onTextChanged(
                            CharSequence s,
                            int start,
                            int before,
                            int count) {

                        updateGreeting(
                                s.toString().trim()
                        );
                    }

                    @Override
                    public void afterTextChanged(
                            Editable s) {
                    }
                }
        );

        // Configure energy slider
        // Positions 0-9 represent energy levels 1-10
        seekBar.setMax(9);

        // Restore saved energy level
        energy = Math.max(1, Math.min(10, energy));
        seekBar.setProgress(energy - 1);

        // No energy label or listener needed.
        // The selected value is read when I'M READY! is pressed.

        // Set up six mood cards
        for (int i = 0; i < moodIds.length; i++) {

            final String label = moods[i];

            TextView emoji = findViewById(moodIds[i]);

            CardView card = (CardView)
                    emoji.getParent().getParent();

            card.setClickable(true);
            card.setFocusable(true);

            card.setContentDescription(
                    "Select " + label + " mood"
            );

            card.setOnClickListener(v -> {

                chooseMood(label, card);

                Toast.makeText(
                        this,
                        label + " selected",
                        Toast.LENGTH_SHORT
                ).show();
            });

            emoji.setOnClickListener(
                    v -> card.performClick()
            );

            // Restore previously selected mood
            if (label.equals(mood)) {
                chooseMood(label, card);
            }
        }

        // I'M READY! button
        ready.setOnClickListener(v -> {

            String entered = nameInput
                    .getText()
                    .toString()
                    .trim()
                    .replaceAll("\\s+", " ");

            // Validate name
            if (entered.isEmpty()) {

                nameInput.setError(
                        "Please enter your name"
                );

                nameInput.requestFocus();
                return;
            }

            if (entered.length() > 40) {

                nameInput.setError(
                        "Use 40 characters or fewer"
                );

                nameInput.requestFocus();
                return;
            }

            // Validate mood
            if (selectedMood == null) {

                Toast.makeText(
                        this,
                        "Please select one mood",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            // Convert slider progress 0-9 to energy 1-10
            int score = seekBar.getProgress() + 1;

            // Validate energy
            if (score < 1 || score > 10) {

                Toast.makeText(
                        this,
                        "Choose energy from 1 to 10",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            // Save user information
            preferences.edit()
                    .putString(
                            "USER_NAME", entered
                    )
                    .putString(
                            "SELECTED_MOOD", selectedMood
                    )
                    .putInt(
                            "ENERGY_SCORE", score
                    )
                    .apply();

            // Open recipe recommendations
            Intent intent = new Intent(
                    MainActivity.this,
                    RecipeDisplay.class
            );

            intent.putExtra(
                    "ENERGY_SCORE", score
            );

            intent.putExtra(
                    "SELECTED_MOOD", selectedMood
            );

            startActivity(intent);
        });
    }

    // Update greeting
    private void updateGreeting(String name) {

        greeting.setText(
                name.isEmpty()
                        ? "Hello!"
                        : "Hello, " + name + "!"
        );
    }

    // Handle mood selection
    private void chooseMood(
            String mood,
            CardView card) {

        // Reset previously selected card
        if (selectedCard != null) {

            selectedCard.setCardBackgroundColor(
                    0xFFFFFFFF
            );

            selectedCard.setCardElevation(2f);

            selectedCard.setScaleX(1f);
            selectedCard.setScaleY(1f);
        }

        // Save new mood selection
        selectedMood = mood;
        selectedCard = card;

        // Highlight selected mood
        card.setCardBackgroundColor(
                0xFFFFD47B
        );

        card.setCardElevation(10f);

        card.setScaleX(1.05f);
        card.setScaleY(1.05f);

        // Keep emoji and card fully opaque
        card.setAlpha(1f);
    }

    // Preserve information during screen rotation
    @Override
    protected void onSaveInstanceState(Bundle out) {

        out.putInt(
                "ENERGY_SCORE",
                seekBar.getProgress() + 1
        );

        out.putString(
                "SELECTED_MOOD",
                selectedMood
        );

        out.putString(
                "USER_NAME",
                nameInput.getText().toString()
        );

        super.onSaveInstanceState(out);
    }
}
