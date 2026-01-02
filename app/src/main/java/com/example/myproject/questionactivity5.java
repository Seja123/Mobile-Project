package com.example.myproject;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class questionactivity5 extends AppCompatActivity {

    String questions[] = {
            // Easy Level
            "Who is the President of India as of 2024?",
            "What is the capital of France?",
            "Which is the largest planet in our solar system?",
            "Who wrote the national anthem of India?",
            "In which year did India gain independence?",
            // Intermediate Level
            "Which country won the FIFA World Cup in 2018?",
            "Who discovered the law of gravitation?",
            "Which river is known as the longest river in the world?",
            "What is the currency of Japan?",
            "Which element has the chemical symbol 'O'?",
            // Hard Level
            "Which country has the highest GDP in the world as of 2024?",
            "Who won the Nobel Prize in Physics in 2022?",
            "Which treaty ended World War I?",
            "What is the SI unit of electric current?",
            "Which organization was formed after World War II to promote international peace and security?"
    };

    String answer[] = {
            // Easy Level Answers
            "Droupadi Murmu", "Paris", "Jupiter", "Rabindranath Tagore", "1947",
            // Intermediate Level Answers
            "France", "Isaac Newton", "Nile", "Yen", "Oxygen",
            // Hard Level Answers
            "United States", "Alain Aspect, John F. Clauser, Anton Zeilinger", "Treaty of Versailles", "Ampere", "United Nations"
    };

    String option[] = {
            // Easy Level Options
            "Narendra Modi", "Droupadi Murmu", "Pratibha Patil", "Ram Nath Kovind",
            "London", "Berlin", "Paris", "Rome",
            "Mars", "Jupiter", "Earth", "Venus",
            "Rabindranath Tagore", "Bankim Chandra Chattopadhyay", "Sarojini Naidu", "Mahatma Gandhi",
            "1945", "1947", "1950", "1962",
            // Intermediate Level Options
            "Brazil", "Germany", "France", "Argentina",
            "Albert Einstein", "Galileo Galilei", "Isaac Newton", "Nikola Tesla",
            "Amazon", "Yangtze", "Mississippi", "Nile",
            "Yuan", "Dollar", "Yen", "Won",
            "Oxygen", "Gold", "Silver", "Helium",
            // Hard Level Options
            "China", "United States", "India", "Germany",
            "Roger Penrose", "Alain Aspect, John F. Clauser, Anton Zeilinger", "Donna Strickland", "Michael Rosbash",
            "Treaty of Paris", "Treaty of Versailles", "Treaty of Rome", "Treaty of Tordesillas",
            "Watt", "Volt", "Ampere", "Ohm",
            "NATO", "United Nations", "League of Nations", "World Health Organization"
    };

    int flag = 0;
    public static int marks = 0, correct = 0, wrong = 0;

    TextView tv;
    Button submitButton, quitButton;
    RadioGroup radioGroup;
    RadioButton rb1, rb2, rb3, rb4;
    private TextView questionNumber;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_questions4);

        tv = findViewById(R.id.tvque);
        questionNumber = findViewById(R.id.DisName);
        submitButton = findViewById(R.id.button3);
        quitButton = findViewById(R.id.btnquit);
        radioGroup = findViewById(R.id.answergroup);
        rb1 = findViewById(R.id.radiobutton1);
        rb2 = findViewById(R.id.radiobutton2);
        rb3 = findViewById(R.id.radiobutton3);
        rb4 = findViewById(R.id.radiobutton4);

        // Set the first question and options
        tv.setText(questions[flag]);
        rb1.setText(option[0]);
        rb2.setText(option[1]);
        rb3.setText(option[2]);
        rb4.setText(option[3]);
        questionNumber.setText((flag + 1) + "/" + questions.length + " Questions");

        submitButton.setOnClickListener(v -> {
            if (radioGroup.getCheckedRadioButtonId() == -1) {
                Toast.makeText(questionactivity5.this, "Please select one choice", Toast.LENGTH_SHORT).show();
                return;
            }

            RadioButton userAnswer = findViewById(radioGroup.getCheckedRadioButtonId());
            String userAnswerText = userAnswer.getText().toString();

            if (userAnswerText.equals(answer[flag])) {
                correct++;
                Toast.makeText(questionactivity5.this, "Correct", Toast.LENGTH_SHORT).show();
            } else {
                wrong++;
                Toast.makeText(questionactivity5.this, "Wrong", Toast.LENGTH_SHORT).show();
            }

            flag++;

            if (flag < questions.length) {
                tv.setText(questions[flag]);
                rb1.setText(option[flag * 4]);
                rb2.setText(option[flag * 4 + 1]);
                rb3.setText(option[flag * 4 + 2]);
                rb4.setText(option[flag * 4 + 3]);
                questionNumber.setText((flag + 1) + "/" + questions.length + " Questions");
            } else {
                marks = correct;
                Intent resultIntent = new Intent(questionactivity5.this, Result5.class);
                startActivity(resultIntent);
                finish();
            }

            radioGroup.clearCheck();
        });

        quitButton.setOnClickListener(v -> {
            Intent quitIntent = new Intent(getApplicationContext(), Result5.class);
            startActivity(quitIntent);
            finish();
        });
    }
}
