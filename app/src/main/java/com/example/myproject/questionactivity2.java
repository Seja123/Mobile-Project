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

public class questionactivity2 extends AppCompatActivity {

    String questions[] = {
            "Choose the synonym of 'Happy':",
            "Fill in the blank: He is as _____ as a fox.",
            "Identify the correct spelling:",
            "Choose the antonym of 'Begin':",
            "Which sentence is grammatically correct?",
            "Complete the idiom: A blessing in _____",
            "Which of the following is an example of a simile?",
            "Identify the sentence with the correct subject-verb agreement:",
            "What is the passive form of: 'The chef cooked the meal.'?",
            "Identify the part of speech of the underlined word: She _quickly_ ran to the store.",
            "What is the meaning of the idiom 'Break the ice'?",
            "Identify the type of sentence: 'Although it was raining, we went for a walk.'",
            "Choose the word that best fits the sentence: The politician was accused of _____ the truth.",
            "Which of the following sentences contains a dangling modifier?",
            "Correct the error in the following sentence: 'Having finished the assignment, the computer was shut down by John.'"
    };

    String answer[] = {
            "Joyful", "Cunning", "Necessary", "End", "He goes to school every day.",
            "Disguise", "She is as brave as a lion.", "The team is winning the match.",
            "The meal was cooked by the chef.", "Adverb",
            "Start a conversation", "Complex", "Distorting",
            "The sentence needs revision to clarify the subject.",
            "John shut down the computer after finishing the assignment."
    };

    String option[] = {
            "Joyful", "Sad", "Angry", "Tired",
            "Brave", "Cunning", "Strong", "Lazy",
            "Necessery", "Necessary", "Necessity", "Nessary",
            "Start", "End", "Continue", "Stop",
            "He goes to school every day.", "He go to school every day.", "He gone to school everyday.", "He going to school everyday.",
            "Sky", "Disguise", "Truth", "World",
            "She is brave.", "She is as brave as a lion.", "She is lion-hearted.", "She was braver than a lion.",
            "The team is winning the match.", "The team are winning the match.", "The team has winning the match.", "The team were winning the match.",
            "The meal was cooked by the chef.", "The meal cooks the chef.", "The chef was cooked by the meal.", "The meal was cooking the chef.",
            "Adjective", "Adverb", "Noun", "Verb",
            "End a conversation", "Make things worse", "Start a conversation", "Avoid someone",
            "Simple", "Complex", "Compound", "Imperative",
            "Distorting", "Maintaining", "Correcting", "Hiding",
            "The politician was blamed for the scandal.", "The sentence needs revision to clarify the subject.",
            "The truth was distorted by the media.", "The modifier is clear in the sentence.",
            "After finishing the assignment, John shut down the computer.",
            "John shut down the computer after finishing the assignment.",
            "The computer was shut down after finishing the assignment by John.",
            "Having finished the assignment, John shut down the computer."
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
        setContentView(R.layout.activity_question2);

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
                    Toast.makeText(questionactivity2.this, "Please select one choice", Toast.LENGTH_SHORT).show();
                    return;
                }

                RadioButton uans = findViewById(radio_g.getCheckedRadioButtonId());
                String ansText = uans.getText().toString();

                if (ansText.equals(answer[flag])) {
                    correct++;
                    Toast.makeText(questionactivity2.this, "Correct", Toast.LENGTH_SHORT).show();
                } else {
                    wrong++;
                    Toast.makeText(questionactivity2.this, "Wrong", Toast.LENGTH_SHORT).show();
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
                    Log.d("QuestionActivity2", "Navigating to Result2");
                    Intent in = new Intent(questionactivity2.this, Result2.class);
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
                Intent intent = new Intent(getApplicationContext(), Result2.class);
                startActivity(intent);
                finish();
            }
        });
    }
}
