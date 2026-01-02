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

public class Result5 extends AppCompatActivity {

    TextView tv1,tv2,tv3;
    Button btnrestart;
    CircularProgressBar circularProgressBar;
    TextView resulttext;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_result5);

        tv1 =(TextView) findViewById(R.id.tvres1);
        tv2 =(TextView) findViewById(R.id.tvres2);
        tv3 =(TextView) findViewById(R.id.tvres3);

        btnrestart=(Button) findViewById(R.id.btnrestart);

        resulttext=findViewById(R.id.resulttext);
        circularProgressBar=findViewById(R.id.circularprogresssbar);
        circularProgressBar.setProgress(questionactivity5.correct);

        StringBuffer sb = new StringBuffer();
        sb.append("Correct Answer : " + questionactivity5.correct + "\n");

        StringBuffer sb2 = new StringBuffer();
        sb2.append("Wrong Answer : " + questionactivity5.wrong+ "\n");


        StringBuffer sb3 = new StringBuffer();
        sb3.append("Final Score : " + questionactivity5.correct+ "\n");

        StringBuffer sb4 = new StringBuffer();
        sb4.append(questionactivity5.correct + "/" + "15");

        tv1.setText(sb);
        tv2.setText(sb2);
        tv3.setText(sb3);
        resulttext.setText(sb4);

        questionactivity5.correct=0;
        questionactivity5.wrong=0;

        btnrestart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Result5.this,Main.class);
                startActivity(intent);
            }
        });


    }
}