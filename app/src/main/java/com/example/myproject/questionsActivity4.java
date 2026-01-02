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

public class questionsActivity4 extends AppCompatActivity {

    String questions[] = {
            // Easy Level
            "The pie chart shows the distribution of a company’s revenue. If the total revenue is ₹50,000 and 20% is from product A, how much is the revenue from product A?",
            "In a bar graph, sales of a product over 5 years are shown. If sales in year 1 were 50 units, and sales in year 5 were 100 units, what is the percentage increase in sales?",
            "If the line graph shows a steady increase in sales from 200 to 400 units over 4 years, what is the average yearly increase in sales?",
            "The table shows the expenses of a family in five categories. If the total monthly expenses are ₹30,000 and 25% is spent on rent, how much is spent on rent?",
            "In a survey of 500 people, 40% prefer tea, 30% prefer coffee, and the rest prefer juice. How many people prefer juice?",

            // Intermediate Level
            "A company’s sales are represented in a stacked bar chart for 4 quarters. If total sales for the year are ₹1,00,000 and sales in Q1 and Q2 are ₹25,000 each, what is the combined percentage of Q1 and Q2 sales?",
            "The table shows the number of students in different classes. If Class A has 20 students and Class B has 30 students, what is the ratio of students in Class A to Class B?",
            "In a pie chart, the section representing product B is 72°. If the total sales are ₹1,44,000, what is the sales value of product B?",
            "A company's profit increases by 15% every year. If the profit in the first year was ₹2,00,000, what will the profit be at the end of the second year?",
            "A graph shows the population of two cities over 5 years. If the population of city X was 1,00,000 in year 1 and increased by 10% each year, what was the population at the end of year 5?",

            // Hard Level
            "A company’s revenue is represented in a pie chart. If the section for product A is 90°, product B is 120°, and the total revenue is ₹2,40,000, what is the difference in revenue between product A and product B?",
            "A bar graph shows the monthly expenses of 4 families. If family A’s rent is ₹10,000 and accounts for 40% of their total expenses, what are family A’s total expenses?",
            "In a line graph showing stock prices over 5 years, the stock price doubles between year 1 and year 5. If the price in year 1 was ₹200, what was the price in year 5?",
            "The table shows the production of a factory for 5 consecutive years. If production increased by 25% from year 1 to year 2 and by 20% from year 2 to year 3, what was the percentage increase in production from year 1 to year 3?",
            "In a bar graph, the sales of 3 products over 4 years are shown. If product C’s sales were ₹50,000 in year 1 and ₹75,000 in year 4, what is the compound annual growth rate (CAGR) of product C’s sales over the 4 years?"
    };

    String answers[] = {
            "₹10,000", "100%", "50 units", "₹7,500", "150",
            "50%", "2:3", "₹28,800", "₹2,30,000", "₹1,46,410",
            "₹20,000", "₹25,000", "₹400", "50%", "11.8%"
    };

    String options[] = {
            "₹5,000", "₹10,000", "₹15,000", "₹20,000",
            "50%", "100%", "75%", "150%",
            "25 units", "50 units", "75 units", "100 units",
            "₹5,000", "₹7,500", "₹10,000", "₹12,500",
            "100", "150", "200", "250",
            "25%", "50%", "75%", "100%",
            "2:3", "3:2", "1:2", "2:1",
            "₹24,800", "₹28,800", "₹32,800", "₹36,800",
            "₹2,00,000", "₹2,15,000", "₹2,30,000", "₹2,45,000",
            "₹1,40,000", "₹1,41,000", "₹1,45,000", "₹1,46,410",
            "₹10,000", "₹15,000", "₹20,000", "₹25,000",
            "₹20,000", "₹22,500", "₹25,000", "₹27,500",
            "₹300", "₹350", "₹400", "₹450",
            "40%", "45%", "50%", "55%",
            "9%", "10.5%", "11.8%", "12.5%"
    };

    int flag = 0;
    public static int marks = 0, correct = 0, wrong = 0;

    TextView tv, questionNumber;
    Button submitButton, quitButton;
    RadioGroup radioGroup;
    RadioButton rb1, rb2, rb3, rb4;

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
        rb1.setText(options[0]);
        rb2.setText(options[1]);
        rb3.setText(options[2]);
        rb4.setText(options[3]);
        questionNumber.setText((flag + 1) + "/" + questions.length + " Questions");

        submitButton.setOnClickListener(v -> {
            if (radioGroup.getCheckedRadioButtonId() == -1) {
                Toast.makeText(questionsActivity4.this, "Please select one choice", Toast.LENGTH_SHORT).show();
                return;
            }

            RadioButton userAnswer = findViewById(radioGroup.getCheckedRadioButtonId());
            String userAnswerText = userAnswer.getText().toString();

            if (userAnswerText.equals(answers[flag])) {
                correct++;
                Toast.makeText(questionsActivity4.this, "Correct", Toast.LENGTH_SHORT).show();
            } else {
                wrong++;
                Toast.makeText(questionsActivity4.this, "Wrong", Toast.LENGTH_SHORT).show();
            }

            flag++;

            if (flag < questions.length) {
                tv.setText(questions[flag]);
                rb1.setText(options[flag * 4]);
                rb2.setText(options[flag * 4 + 1]);
                rb3.setText(options[flag * 4 + 2]);
                rb4.setText(options[flag * 4 + 3]);
                questionNumber.setText((flag + 1) + "/" + questions.length + " Questions");
            } else {
                marks = correct;
                Intent resultIntent = new Intent(questionsActivity4.this, Result4.class);
                startActivity(resultIntent);
                finish();
            }

            radioGroup.clearCheck();
        });

        quitButton.setOnClickListener(v -> {
            Intent quitIntent = new Intent(getApplicationContext(), Result4.class);
            startActivity(quitIntent);
            finish();
        });
    }
}
