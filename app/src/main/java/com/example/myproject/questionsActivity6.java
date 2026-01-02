package com.example.myproject;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class questionsActivity6 extends AppCompatActivity {

    String questions[] = {
            // Easy Level
            "What is the output of the following code?\n\nint x = 5;\nSystem.out.println(x + 2);",
            "Which data type is used to store decimal numbers in Java?",
            "What does 'int' represent in programming?",
            "What is the correct way to declare a variable in Java?",
            "Which of the following is used for a single-line comment in Java?",

            // Intermediate Level
            "What will be the output of the following code?\n\nint[] arr = {1, 2, 3, 4, 5};\nSystem.out.println(arr[2]);",
            "Which of the following correctly checks if 'a' is greater than 'b'?",
            "How do you create an instance of a class in Java?",
            "What is the output of the following code?\n\nfor(int i = 0; i < 5; i++) {\n    if(i == 3) {\n        break;\n    }\n    System.out.println(i);\n}",
            "What does the 'continue' statement do in a loop?",

            // Hard Level
            "What is the time complexity of searching for an element in a binary search tree (BST) in the worst case?",
            "What is the difference between '==' and '.equals()' in Java?",
            "What is the output of the following code?\n\nString s1 = 'Hello';\nString s2 = 'Hello';\nSystem.out.println(s1 == s2);",
            "Explain the difference between stack memory and heap memory in Java.",
            "What does the 'static' keyword do in Java?"
    };

    String answer[] = {
            // Easy Level Answers
            "7", "float", "Integer data type", "int x = 5;", "//",
            // Intermediate Level Answers
            "3", "a > b", "new ClassName();", "0 1 2", "Skips the current iteration and moves to the next",
            // Hard Level Answers
            "O(n)", "'==' compares references, '.equals()' compares values", "true",
            "Stack memory is used for static memory allocation, and heap memory is used for dynamic memory allocation.",
            "Defines a class or method as belonging to the class rather than instances."
    };

    String option[] = {
            // Easy Level Options
            "5", "6", "7", "8",
            "int", "float", "char", "boolean",
            "Floating-point number", "Integer data type", "String", "Boolean",
            "int x = 5;", "5 = int x;", "int: x = 5;", "int = x 5;",
            "//", "/* */", "<!-- -->", "#",
            // Intermediate Level Options
            "1", "2", "3", "4",
            "a = b", "a > b", "a => b", "a < b",
            "class instance = new();", "new ClassName();", "ClassName class = new;", "class new()",
            "0 1 2", "1 2 3", "0 1 3", "0 1 2 3",
            "Ends the loop", "Skips the current iteration and moves to the next", "Exits the function", "Continues execution from the next line of code",
            // Hard Level Options
            "O(log n)", "O(n)", "O(n log n)", "O(1)",
            "'==' compares references, '.equals()' compares values", "'==' compares values, '.equals()' compares references", "Both compare values", "Both compare references",
            "true", "false", "null", "error",
            "Stack memory is used for dynamic memory allocation, and heap memory is used for static memory allocation.", "Stack memory is faster than heap memory.", "Heap memory is used for static memory allocation.", "Stack memory is used for object storage.",
            "Creates an instance of the class", "Defines a class or method as belonging to the class rather than instances", "Used to inherit from other classes", "Used to define abstract classes"
    };

    int flag = 0;
    public static int marks = 0, correct = 0, wrong = 0;

    TextView tv;
    Button submitbutton, quitbutton;
    RadioGroup radio_g;
    RadioButton rb1, rb2, rb3, rb4;
    private TextView questionnumber;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_questions6);

        final TextView score = (TextView) findViewById(R.id.textview4);
        questionnumber = findViewById(R.id.DisName);
        submitbutton = (Button) findViewById(R.id.button3);
        quitbutton = (Button) findViewById(R.id.btnquit);
        tv = (TextView) findViewById(R.id.tvque);

        radio_g = (RadioGroup) findViewById(R.id.answergroup);
        rb1 = (RadioButton) findViewById(R.id.radiobutton1);
        rb2 = (RadioButton) findViewById(R.id.radiobutton2);
        rb3 = (RadioButton) findViewById(R.id.radiobutton3);
        rb4 = (RadioButton) findViewById(R.id.radiobutton4);

        // Set first question
        tv.setText(questions[flag]);
        rb1.setText(option[0]);
        rb2.setText(option[1]);
        rb3.setText(option[2]);
        rb4.setText(option[3]);

        submitbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (radio_g.getCheckedRadioButtonId() == -1) {
                    Toast.makeText(questionsActivity6.this, "Please select one choice", Toast.LENGTH_SHORT).show();
                    return;
                }

                RadioButton uans = findViewById(radio_g.getCheckedRadioButtonId());
                String ansText = uans.getText().toString();

                if (ansText.equals(answer[flag])) {
                    correct++;
                    Toast.makeText(questionsActivity6.this, "Correct", Toast.LENGTH_SHORT).show();
                } else {
                    wrong++;
                    Toast.makeText(questionsActivity6.this, "Wrong", Toast.LENGTH_SHORT).show();
                }

                flag++;

                if (flag < questions.length) {
                    tv.setText(questions[flag]);
                    rb1.setText(option[flag * 4]);
                    rb2.setText(option[flag * 4 + 1]);
                    rb3.setText(option[flag * 4 + 2]);
                    rb4.setText(option[flag * 4 + 3]);

                    questionnumber.setText((flag + 1) + "/" + questions.length + " Questions");
                } else {
                    marks = correct;
                    Intent resultIntent = new Intent(questionsActivity6.this, result6.class);
                    resultIntent.putExtra("marks", marks); // Pass marks to result screen
                    startActivity(resultIntent);
                    finish();
                }

                radio_g.clearCheck();
            }
        });

        quitbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent quitIntent = new Intent(getApplicationContext(), result6.class);
                startActivity(quitIntent);
                finish();
            }
        });
    }
}
