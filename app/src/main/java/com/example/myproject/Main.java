package com.example.myproject;
import com. example. myproject. R;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;


import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;


import com.google.android.material.navigation.NavigationView;

import firebase.com.protolitewrapper.BuildConfig;

public class Main extends AppCompatActivity {


    NavigationView navigationView;
    ActionBarDrawerToggle actionBarDrawerToggle;

    DrawerLayout drawerLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.drawerlayout);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        navigationView = findViewById(R.id.navigation_view);
        navigationView.setItemIconTintList(null);
        drawerLayout = findViewById(R.id.drawer);
        actionBarDrawerToggle = new ActionBarDrawerToggle(this, drawerLayout, toolbar, R.string.open,R.string.close);
        drawerLayout.addDrawerListener(actionBarDrawerToggle);
        actionBarDrawerToggle.syncState();
        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();

                if (id == R.id.facebookPage) {
                    // Handle facebookPage
                } else if (id == R.id.website) {
                    // Handle website
                } else if (id == R.id.nav_privacy_policy) {
                    // Handle privacy policy
                } else if (id == R.id.nav_terms_conditions) {
                    // Handle terms and conditions
                } else if (id == R.id.more) {
                    // Handle more
                } else if (id == R.id.nav_rate) {
                    Uri uri = Uri.parse("market://details?id=" + getApplication().getPackageName());
                    Intent goToMarket = new Intent(Intent.ACTION_VIEW, uri);
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                        goToMarket.addFlags(Intent.FLAG_ACTIVITY_NO_HISTORY |
                                Intent.FLAG_ACTIVITY_NEW_DOCUMENT |
                                Intent.FLAG_ACTIVITY_MULTIPLE_TASK);
                    }
                    try {
                        startActivity(goToMarket);
                    } catch (ActivityNotFoundException e) {
                        startActivity(new Intent(Intent.ACTION_VIEW,
                                Uri.parse("http://play.google.com/store/apps/details?id=" + getApplication().getPackageName())));
                    }

                } else if (id == R.id.nav_share) {
                    // Handle share
                    Intent shareIntent = new Intent(Intent.ACTION_SEND);
                    shareIntent.setType("text/plain");
                    shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Quiz App");
                    String shareMessage = "This Is Best Application For Quiz App.\n\n";
                    shareMessage = shareMessage + "https://play.google.com/store/apps/details?id=" + BuildConfig.APPLICATION_ID;
                    shareIntent.putExtra(Intent.EXTRA_TEXT, shareMessage);
                    startActivity(Intent.createChooser(shareIntent, "choose one"));
                }

                return true;
            }
        });
    }
    public void logicalthink(View view) {
        Intent intent = new Intent(Main.this,questionsActivity3.class);
        startActivity(intent);


    }

    public void Numerical(View view) {
        Intent intent = new Intent(Main.this,questionsActivity.class);
        startActivity(intent);
    }

    public void Programming(View view) {
        Intent intent = new Intent(Main.this,questionsActivity6.class);
        startActivity(intent);
    }

    public void VerbalAbility(View view) {
        Intent intent = new Intent(Main.this,questionactivity2.class);
        startActivity(intent);
    }

    public void DataInterpretation(View view) {
        Intent intent = new Intent(Main.this,questionsActivity4.class);
        startActivity(intent);
    }

    public void GK(View view) {
        Intent intent = new Intent(Main.this,questionactivity5.class);
        startActivity(intent);
    }
}




