package com.mahmoud.subwayrunner;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends Activity {

    private TextView scoreText;
    private TextView gameOverText;
    private Button restartButton;
    private int score = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        scoreText = findViewById(R.id.scoreText);
        gameOverText = findViewById(R.id.gameOverText);
        restartButton = findViewById(R.id.restartButton);

        restartButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                score = 0;
                scoreText.setText("النتيجة: 0");
                gameOverText.setVisibility(View.GONE);
                restartButton.setVisibility(View.GONE);
            }
        });
    }
}
