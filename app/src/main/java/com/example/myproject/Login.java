package com.example.myproject;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;


import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;




public class Login extends AppCompatActivity {


    EditText memail,mpassword;
    TextView mcreatetext;
    Button mloginbtn;
    ProgressBar mprogressbar;

   FirebaseAuth fauth;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_login);

        memail = findViewById(R.id.email);
        mpassword = findViewById(R.id.password);
        mprogressbar = findViewById(R.id.progressbar);
        mloginbtn=findViewById(R.id.login);
        mcreatetext=findViewById(R.id.createtext);

        fauth = FirebaseAuth.getInstance();



        mcreatetext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                startActivity(new Intent(getApplicationContext(), Register.class));
                finish();
            }
        });



        mloginbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {



                String email = memail.getText().toString().trim();
                String password = mpassword.getText().toString().trim();

                if(TextUtils.isEmpty(email)){
                    memail.setError("Email is required");
                    return;
                }

                if(TextUtils.isEmpty(password)){
                    memail.setError("Password is required");
                    return;
                }

                if(password.length()<6){
                    mpassword.setError("Password must greater than 6 charcters");
                    return;
                }

                mprogressbar.setVisibility(View.VISIBLE);


                fauth.signInWithEmailAndPassword(email,password).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if (task.isSuccessful()){
                            Toast.makeText(Login.this, "Log in Successful ", Toast.LENGTH_SHORT).show();
                            startActivity(new Intent(getApplicationContext(), Main.class));
                        }
                        else{
                            Toast.makeText(Login.this, "Error !" + task.getException(), Toast.LENGTH_SHORT).show();
                            mprogressbar.setVisibility(View.GONE);
                        }
                    }
                });





            }
        });




    }
}