package com.example.guess5_with_shared_prefrences;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;


public class WinnerActivity extends AppCompatActivity  {
    private TextView tvname;
    private TextView tries;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_winner);
        Intent intent=getIntent();
//        String n=intent.getStringExtra("name");
        SharedPreferences sharedpref2=getSharedPreferences("Daniel", Context.MODE_PRIVATE);
        String n = sharedpref2.getString("username","Name Not Found");
        tvname=findViewById(R.id.tvNameWin);
        tvname.setText(n);
        int t=intent.getIntExtra("tries",0);

        tries=findViewById(R.id.tvTries);
        tries.setText("Tries: "+String.valueOf(t));


    }
}