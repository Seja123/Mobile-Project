package com.example.myproject;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Splashscreen extends AppCompatActivity {

    Animation top_anim, bottom_anim;
    ImageView image;
    TextView logo, slogan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splashscreen);

        image = findViewById(R.id.imageview);
        logo = findViewById(R.id.textview);
        slogan = findViewById(R.id.textview2);

        top_anim = AnimationUtils.loadAnimation(this, R.anim.top_animation);
        bottom_anim = AnimationUtils.loadAnimation(this, R.anim.bottom_animation);

        image.setAnimation(top_anim);
        logo.setAnimation(bottom_anim);
        slogan.setAnimation(bottom_anim);

        // Delay for the splash screen (3 seconds)
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                // Always go to Register activity after the splash screen
                startActivity(new Intent(Splashscreen.this,Register.class));
                finish();
            }
        }, 3000);
    }
}
