package com.example.simongame;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class WelcomeActivity extends AppCompatActivity {

    private TextView tvHighScore;
    private EditText etUsername;

    public static final String PREFS = "simon_prefs";
    public static final String KEY_HIGHSCORES = "highscores";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        etUsername = findViewById(R.id.etUsername);
        Button btnStart = findViewById(R.id.btnStart);
        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) Button btnRules = findViewById(R.id.btnRules);
        tvHighScore = findViewById(R.id.tvHighScore);

        updateHighScoreLabel();

        btnStart.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();
            if (username.isEmpty()) {
                username = "Player"; // Default name if empty
            }
            Intent i = new Intent(WelcomeActivity.this, GameActivity.class);
            i.putExtra("USERNAME_KEY", username);
            startActivity(i);
        });

        btnRules.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Rules")
                    .setMessage(
                            "1) Watch the color sequence.\n" +
                                    "2) Click on the colors in the same order.\n" +
                                    "3) Each correct round adds one more color to the sequence.\n" +
                                    "4) If you make a mistake, it's game over.\n\n" +
                                    "Have fun!"
                    )
                    .setPositiveButton("OK", null)
                    .show();
        });
    }

    private void updateHighScoreLabel() {
        SharedPreferences sp = getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        String savedScores = sp.getString(KEY_HIGHSCORES, "");

        if (savedScores.isEmpty()) {
            tvHighScore.setText("High Score: 0");
            return;
        }

        String[] entries = savedScores.split(",");
        List<UserScore> userScores = new ArrayList<>();

        for (String entry : entries) {
            String[] parts = entry.split("\\|");
            if (parts.length == 2) {
                String user = parts[0].trim();
                int score;
                try {
                    score = Integer.parseInt(parts[1].trim());
                } catch (NumberFormatException e) {
                    continue;
                }
                userScores.add(new UserScore(user, score));
            }
        }

        Collections.sort(userScores, (a, b) -> b.score - a.score);

        int limit = Math.min(10, userScores.size());

        StringBuilder sb = new StringBuilder();
        sb.append("              TOP 10 SCORE\n");
        sb.append("         \n");
        sb.append(String.format("%-15s %-15s %5s\n", "No.", "Player", "Score"));
        sb.append("-------------------------------------\n");

        for (int i = 0; i < limit; i++) {
            UserScore us = userScores.get(i);
            String medal = "";
            if (i == 0) {
                medal = "\uD83E\uDD47 "; // Gold medal
            } else if (i == 1) {
                medal = "\uD83E\uDD48 "; // Silver medal
            } else if (i == 2) {
                medal = "\uD83E\uDD49 "; // Bronze medal
            }
            String playerWithMedal = medal + us.username;
            sb.append(String.format("%-15d %-15s %5d\n", i + 1, playerWithMedal, us.score));
        }

        tvHighScore.setText(sb.toString());
    }

    private static class UserScore {
        String username;
        int score;

        UserScore(String username, int score) {
            this.username = username;
            this.score = score;
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateHighScoreLabel();
    }
}

