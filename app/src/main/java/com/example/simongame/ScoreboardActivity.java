package com.example.simongame;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ScoreboardActivity extends AppCompatActivity {

    public static final String PREFS = "simon_prefs";
    public static final String KEY_HIGHSCORE = "highscore";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scoreboard);

        TextView tvResultTitle = findViewById(R.id.tvResultTitle);
        TextView tvFinalScore = findViewById(R.id.tvFinalScore);
        TextView tvHighScore = findViewById(R.id.tvHighScore);
        Button btnPlayAgain = findViewById(R.id.btnPlayAgain);
        Button btnBackHome = findViewById(R.id.btnBackHome);

        // Intent'ten username'i al
        String username = getIntent().getStringExtra("USERNAME_KEY");
        if (username == null || username.isEmpty()) {
            username = "Player"; // Varsayılan isim
        }

        // "Oyun Bitti [username] İyi işti" olarak yaz
        tvResultTitle.setText("GAME OVER " + username );

        // Intent'ten skor al (örnek olarak 0, oyun sonunda gönderilmesi lazım)
        int score = getIntent().getIntExtra("score", 0);
        tvFinalScore.setText("Score: " + score);

        // En yüksek skoru güncelle ve göster
        int high = updateAndGetHighScore(score, this);
        tvHighScore.setText("Highest Score: " + high);

        btnPlayAgain.setOnClickListener(v -> {
            startActivity(new Intent(this, GameActivity.class));
            finish();
        });

        btnBackHome.setOnClickListener(v -> {
            startActivity(new Intent(this, WelcomeActivity.class));
            finish();
        });
    }

    public static int updateAndGetHighScore(int score, Context ctx) {
        SharedPreferences sp = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        int current = sp.getInt(KEY_HIGHSCORE, 0);
        if (score > current) {
            sp.edit().putInt(KEY_HIGHSCORE, score).apply();
            return score;
        }
        return current;
    }
}
