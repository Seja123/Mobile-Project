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
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class questionsActivity extends AppCompatActivity {


    String questions[] = {

            "What is 25% of 200?",
            "If you have ₹500 and spend ₹200, how much is left?",
            "What is the value of 12 × 5?",
            "If you divide 100 by 5, the result is:",
            "Find the next number in the series: 2, 4, 6, 8, ...\n",
            "Find the HCF of 24 and 36:\n",
            "A man can complete a work in 10 days. How long will it take two men working together to complete the same work?",
            "If a car travels 90 km in 2 hours, what is its speed in km/h?",
            "If a shirt costs ₹400 after a 20% discount, what was its original price?",
            "If a = 5, b = 3, find (a² - b²):",
            "If x + 1/x = 4, find the value of x² + 1/x²:",
            "A person borrowed ₹8000 at 5% per annum simple interest. What amount will he pay at the end of 2 years?",
            "What is the cube root of 216?",
            "If the radius of a circle is doubled, how will its area change?",
            "A sum of money becomes ₹1500 in 2 years and ₹1800 in 3 years at simple interest. Find the rate of interest."

    };
    String answer[] = {
            "50",
            "300",
            "60",
            "20",
            "10",
            "12",
            "5 days",
            "45",
            "₹500",
            "16",
            "14",
            "₹8800",
            "6",
            "Quadruples",
            "10%"


    };
    String option[] = {


            "40", "50", "45", "60",
            "200","300", "250", "100",
            "50","60", "55", "65",
            "15","20", "25", "30",
            "10","12","11","9",
            "6","12","8","10",
            "4 days"," 5 days","6 days","7 days",
            "30","40","60","50",
            "₹480","₹500","₹520","₹600",
            "16","25","34","19",
            "16","14","12","8",
            "₹8500","₹8800","8400","₹9000",
            "6","7","8","9",
            "Doubles","Triples","Quadruples","Remains the same",
            "10%","15%","20%","30%"


    };

    int flag=0;

    public static int marks=0,correct=0,wrong=0;


    TextView tv;
    Button submitbutton,quitbutton;
    RadioGroup radio_g;
    RadioButton rb1,rb2,rb3,rb4;
    private TextView questionnumber;





    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_questions);


        final TextView score = (TextView) findViewById(R.id.textview3);
        TextView textView = (TextView) findViewById(R.id.DisName);
        Intent intent = getIntent();

        questionnumber =findViewById(R.id.DisName);
        submitbutton =(Button) findViewById(R.id.button3);
        quitbutton =(Button) findViewById(R.id.btnquit);
        tv = (TextView)  findViewById(R.id.tvque);


        radio_g =(RadioGroup) findViewById(R.id.answergroup);
        rb1 = (RadioButton)  findViewById(R.id.radiobutton1);
        rb2 = (RadioButton)  findViewById(R.id.radiobutton2);
        rb3 = (RadioButton)  findViewById(R.id.radiobutton3);
        rb4 = (RadioButton)  findViewById(R.id.radiobutton4);

        tv.setText(questions[flag]);
        rb1.setText(option[0]);
        rb2.setText(option[1]);
        rb3.setText(option[2]);
        rb4.setText(option[3]);

        submitbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                if (radio_g.getCheckedRadioButtonId()== -1){
                    Toast.makeText(questionsActivity.this, "Please select one choice", Toast.LENGTH_SHORT).show();
                    return;
                }

                RadioButton uans = (RadioButton)  findViewById(radio_g.getCheckedRadioButtonId());
                String ansText = uans.getText().toString();

                if(ansText.equals(answer[flag])){
                    correct++;
                    Toast.makeText(questionsActivity.this, "Correct", Toast.LENGTH_SHORT).show();
                }
                else {
                    wrong++;
                    Toast.makeText(questionsActivity.this, "Wrong", Toast.LENGTH_SHORT).show();
                }
                flag++;
                if(score!=null){
                    score.setText(""+correct);

                    if (flag<questions.length){
                        tv.setText(questions[flag]);
                        rb1.setText(option[flag*4]);
                        rb2.setText(option[flag*4+1]);
                        rb3.setText(option[flag*4+2]);
                        rb4.setText(option[flag*4+3]);

                        questionnumber.setText(flag+"/"+questions.length+"Questions");
                    }
                    else {
                        marks=correct;
                        Intent in =new Intent(questionsActivity.this,Result.class);
                        startActivity(in);
                    }

                    radio_g.clearCheck();
                }
            }
        });


        quitbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(),Result.class);
                startActivity(intent);
            }
        });

    }
}