package com.example.myproject;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.mikhaellopez.circularprogressbar.CircularProgressBar;

public class Result3 extends AppCompatActivity {

    TextView tv1,tv2,tv3;
    Button btnrestart;
    CircularProgressBar circularProgressBar;
    TextView resulttext;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_result3);

        tv1 =(TextView) findViewById(R.id.tvres1);
        tv2 =(TextView) findViewById(R.id.tvres2);
        tv3 =(TextView) findViewById(R.id.tvres3);

        btnrestart=(Button) findViewById(R.id.btnrestart);

        resulttext=findViewById(R.id.resulttext);
        circularProgressBar=findViewById(R.id.circularprogresssbar);
        circularProgressBar.setProgress(questionsActivity3.correct);

        StringBuffer sb = new StringBuffer();
        sb.append("Correct Answer : " + questionsActivity3.correct + "\n");

        StringBuffer sb2 = new StringBuffer();
        sb2.append("Wrong Answer : " + questionsActivity3.wrong+ "\n");


        StringBuffer sb3 = new StringBuffer();
        sb3.append("Final Score : " + questionsActivity3.correct+ "\n");

        StringBuffer sb4 = new StringBuffer();
        sb4.append(questionsActivity3.correct + "/" + "15");

        tv1.setText(sb);
        tv2.setText(sb2);
        tv3.setText(sb3);
        resulttext.setText(sb4);

        questionsActivity3.correct=0;
        questionsActivity3.wrong=0;

        btnrestart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Result3.this,Main.class);
                startActivity(intent);
            }
        });


    }
}