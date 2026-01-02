package com.example.myproject; // Replace with your package name

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Programming extends AppCompatActivity {

    private int score = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_numerical);

        setupButtons();
    }

    private void setupButtons() {
        // Easy Questions
        setupEasyQuestions();

        // Intermediate Questions
        setupIntermediateQuestions();

        // Hard Questions
        setupHardQuestions();

        // Submit Button Logic
        Button submitButton = findViewById(R.id.submitButton);
        submitButton.setOnClickListener(view -> showScore());
    }

    private void setupEasyQuestions() {
        Button option1_1 = findViewById(R.id.option1_1);
        Button option1_2 = findViewById(R.id.option1_2);
        Button option1_3 = findViewById(R.id.option1_3);
        Button option1_4 = findViewById(R.id.option1_4);

        option1_1.setOnClickListener(view -> checkAnswer(option1_1, true));
        option1_2.setOnClickListener(view -> checkAnswer(option1_2, false));
        option1_3.setOnClickListener(view -> checkAnswer(option1_3, false));
        option1_4.setOnClickListener(view -> checkAnswer(option1_4, false));
    }

    private void setupIntermediateQuestions() {
        Button option2_1 = findViewById(R.id.option2_1);
        Button option2_2 = findViewById(R.id.option2_2);
        Button option2_3 = findViewById(R.id.option2_3);
        Button option2_4 = findViewById(R.id.option2_4);

        Button option3_1 = findViewById(R.id.option3_1);
        Button option3_2 = findViewById(R.id.option3_2);
        Button option3_3 = findViewById(R.id.option3_3);
        Button option3_4 = findViewById(R.id.option3_4);

        option2_1.setOnClickListener(view -> checkAnswer(option2_1, true));
        option2_2.setOnClickListener(view -> checkAnswer(option2_2, false));
        option2_3.setOnClickListener(view -> checkAnswer(option2_3, false));
        option2_4.setOnClickListener(view -> checkAnswer(option2_4, false));

        option3_1.setOnClickListener(view -> checkAnswer(option3_1, true));
        option3_2.setOnClickListener(view -> checkAnswer(option3_2, false));
        option3_3.setOnClickListener(view -> checkAnswer(option3_3, false));
        option3_4.setOnClickListener(view -> checkAnswer(option3_4, false));
    }

    private void setupHardQuestions() {
        Button option4_1 = findViewById(R.id.option4_1);
        Button option4_2 = findViewById(R.id.option4_2);
        Button option4_3 = findViewById(R.id.option4_3);
        Button option4_4 = findViewById(R.id.option4_4);

        Button option5_1 = findViewById(R.id.option5_1);
        Button option5_2 = findViewById(R.id.option5_2);
        Button option5_3 = findViewById(R.id.option5_3);
        Button option5_4 = findViewById(R.id.option5_4);

        option4_1.setOnClickListener(view -> checkAnswer(option4_1, true));
        option4_2.setOnClickListener(view -> checkAnswer(option4_2, false));
        option4_3.setOnClickListener(view -> checkAnswer(option4_3, false));
        option4_4.setOnClickListener(view -> checkAnswer(option4_4, false));

        option5_1.setOnClickListener(view -> checkAnswer(option5_1, true));
        option5_2.setOnClickListener(view -> checkAnswer(option5_2, false));
        option5_3.setOnClickListener(view -> checkAnswer(option5_3, false));
        option5_4.setOnClickListener(view -> checkAnswer(option5_4, false));
    }

    private void checkAnswer(Button option, boolean isCorrect) {
        if (isCorrect) {
            option.setBackgroundColor(Color.GREEN);
            score++;
        } else {
            option.setBackgroundColor(Color.RED);
        }
        disableButtons(option);
    }

    private void disableButtons(Button selectedButton) {
        // Disable all buttons in the parent ViewGroup after one is selected
        ViewGroup parent = (ViewGroup) selectedButton.getParent();
        for (int i = 0; i < parent.getChildCount(); i++) {
            View view = parent.getChildAt(i);
            if (view instanceof Button && view != selectedButton) {
                view.setEnabled(false);
            }
        }
    }

    private void showScore() {
        Toast.makeText(this, "Your score: " + score, Toast.LENGTH_LONG).show();
    }

    public void NumericalAbility(View view) {
    }
}