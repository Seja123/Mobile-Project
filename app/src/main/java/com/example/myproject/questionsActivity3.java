package com.example.myproject;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class questionsActivity3 extends AppCompatActivity {

    String questions[] = {
            // Easy Level
            "Which number comes next in the series: 2, 4, 6, 8, ...?",
            "Find the odd one out: Dog, Cat, Lion, Cow",
            "What comes next in the pattern: A, B, C, D, ...?",
            "Which number is missing in the sequence: 5, 10, __, 20, 25?",
            "All dogs are animals. Some animals are cats. Therefore, some dogs are cats. Is this conclusion valid?",
            // Intermediate Level
            "What comes next in the series: 1, 1, 2, 3, 5, 8, ...?",
            "If A is the mother of B, and B is the mother of C, how is A related to C?",
            "Which number comes next in the pattern: 2, 6, 12, 20, 30, ...?",
            "In a family of six members, there are two married couples. How many males are there in the family if two are females?",
            "If Peter is twice as old as Paul was three years ago, and Paul is 20 now, how old is Peter?",
            // Hard Level
            "If it takes 5 machines 5 minutes to make 5 widgets, how long would it take 100 machines to make 100 widgets?",
            "A clock shows the time as 3:15. What is the angle between the minute hand and the hour hand?",
            "Five people P, Q, R, S, and T are sitting around a circular table. Q is between P and R. Who is sitting directly opposite T?",
            "A bat and a ball together cost ₹110. The bat costs ₹100 more than the ball. What is the cost of the ball?",
            "In a class of 60 students, 45 students speak English, 25 speak Hindi, and 10 speak both. How many students speak only English?"
    };

    String answer[] = {
            // Easy Level Answers
            "10", "Lion", "E", "15", "False",
            // Intermediate Level Answers
            "13", "Grandmother", "42", "2", "36",
            // Hard Level Answers
            "5 minutes", "7.5°", "Q", "₹5", "35"
    };

    String option[] = {
            // Easy Level Options
            "9", "10", "12", "11",
            "Cat", "Lion", "Cow", "Dog",
            "E", "F", "G", "H",
            "12", "14", "15", "18",
            "True", "False", "None" ,"Both" ,


            // Intermediate Level Options
            "10", "12", "13", "14",
            "Mother", "Grandmother", "Aunt", "Sister",
            "36", "38", "40", "42",
            "2", "3", "4", "5",
            "36", "34", "40", "30",
            // Hard Level Options
            "100 minutes", "5 minutes", "20 minutes", "10 minutes",
            "7.5°", "12.5°", "22.5°", "30°",
            "P", "Q", "S", "R",
            "₹5", "₹10", "₹15", "₹20",
            "20", "25", "35", "40"
    };

    int flag = 0;
    public static int marks = 0, correct = 0, wrong = 0;

    TextView tv, questionnumber;
    Button submitbutton, quitbutton;
    RadioGroup radio_g;
    RadioButton rb1, rb2, rb3, rb4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_questions3);

        questionnumber = findViewById(R.id.DisName);
        submitbutton = findViewById(R.id.button3);
        quitbutton = findViewById(R.id.btnquit);
        tv = findViewById(R.id.tvque);

        radio_g = findViewById(R.id.answergroup);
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
        questionnumber.setText((flag + 1) + "/" + questions.length + " Questions");

        submitbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (radio_g.getCheckedRadioButtonId() == -1) {
                    Toast.makeText(questionsActivity3.this, "Please select one choice", Toast.LENGTH_SHORT).show();
                    return;
                }

                RadioButton uans = findViewById(radio_g.getCheckedRadioButtonId());
                String ansText = uans.getText().toString();

                if (ansText.equals(answer[flag])) {
                    correct++;
                    Toast.makeText(questionsActivity3.this, "Correct", Toast.LENGTH_SHORT).show();
                } else {
                    wrong++;
                    Toast.makeText(questionsActivity3.this, "Wrong", Toast.LENGTH_SHORT).show();
                }

                flag++;

                if (flag < questions.length) {
                    // Load the next question
                    tv.setText(questions[flag]);
                    rb1.setText(option[flag * 4]);
                    rb2.setText(option[flag * 4 + 1]);
                    rb3.setText(option[flag * 4 + 2]);
                    rb4.setText(option[flag * 4 + 3]);
                    questionnumber.setText((flag + 1) + "/" + questions.length + " Questions");
                } else {
                    // Navigate to result page
                    marks = correct;
                    Log.d("questionsActivity3", "Navigating to Result3, correct: " + correct + ", wrong: " + wrong);
                    Intent in = new Intent(questionsActivity3.this, Result3.class);
                    startActivity(in);
                    finish(); // End the activity
                }

                // Clear the radio group selection
                radio_g.clearCheck();
            }
        });

        quitbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                marks = correct; // Assign marks to ensure score is displayed in Result3
                Intent intent = new Intent(getApplicationContext(), Result3.class);
                startActivity(intent);
                finish();
            }
        });
    }
}
