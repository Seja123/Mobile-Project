package com.example.myproject;

import static com.example.myproject.FirebaseAuth.*;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.content.Intent;
import android.view.*;
import android.widget.Toast;

import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;

import java.util.HashMap;
import java.util.Map;


public class Register extends AppCompatActivity {

    public static final String TAG = "TAG";

    EditText  mfullname,memail,mpassword,mphone;
    Button mRegister;
    TextView mLogin;
    ProgressBar mprogressbar;

    String Userid;

    FirebaseAuth fauth;
    FirebaseFirestore fstore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_register);

        mfullname = findViewById(R.id.fullname);
        memail = findViewById(R.id.email);
        mpassword = findViewById(R.id.password);
        mphone = findViewById(R.id.phone);
        mRegister= findViewById(R.id.register);
        mLogin = findViewById( R.id.createtext);
        mprogressbar = findViewById(R.id.progressbar);

        fauth= FirebaseAuth.getInstance();
        fstore= FirebaseFirestore.getInstance();

        if (fauth.getCurrentUser()!=null){
            startActivity(new Intent(getApplicationContext(), Main.class));
            finish();
        }


        mLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Register.this, Login.class);
                startActivity(intent);
            }
        });

        mRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                final String email = memail.getText().toString().trim();
                String password = mpassword.getText().toString().trim();
                final String phone = mphone.getText().toString();
                final String fullname = mfullname.getText().toString();

                if (TextUtils.isEmpty(email)) {

                    memail.setError("Email is Required");
                    return;
                }
                if (TextUtils.isEmpty(password)) {

                    mpassword.setError("Password is required");
                    return;
                }

                if (password.length() < 6) {
                    mpassword.setError("Password must be of 6 or greater than 6 letters");
                    return;
                }
                mprogressbar.setVisibility(View.VISIBLE);


                fauth.createUserWithEmailAndPassword(email,password).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {


                        if(task.isSuccessful()){
                            FirebaseUser fuser = fauth.getCurrentUser();
                            fuser.sendEmailVerification().addOnSuccessListener(new OnSuccessListener<Void>() {
                                @Override
                                public void onSuccess(Void unused) {


                                    Toast.makeText(Register.this, "Register Succesful", Toast.LENGTH_SHORT).show();
                                }
                            }).addOnFailureListener(new OnFailureListener() {
                                @Override
                                public void onFailure(@NonNull Exception e) {

                                    Log.d(TAG,"OnFailure : Email not sent" + e.getMessage());
                                }
                            });

                            Toast.makeText(Register.this, "User Created", Toast.LENGTH_SHORT).show();
                            Userid = fauth.getCurrentUser().getUid();
                            DocumentReference documentReference = fstore.collection("users").document(Userid);
                            Map<String,Object> user = new HashMap<>();
                            user.put("fname",fullname);
                            user.put("email",email);
                            user.put("phone",phone);
                            documentReference.set(user).addOnSuccessListener(new OnSuccessListener<Void>() {
                                @Override
                                public void onSuccess(Void unused) {
                                    Log.d(TAG,"onSuccess : User Profile is created for " + Userid);
                                }
                            }).addOnFailureListener(new OnFailureListener() {
                                @Override
                                public void onFailure(@NonNull Exception e) {
                                    Log.d(TAG, "onFailure :" + e.toString());
                                }
                            });

                            startActivity(new Intent(getApplicationContext(), Main.class));


                        }
                        else {
                            Toast.makeText(Register.this, "Error !"+ task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                });






            }

        });

    }
}

