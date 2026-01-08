package com.example.guess5_with_shared_prefrences;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {
    private Button btnplus;
    private TextView tvnum;
    private Button btnminus;
    private Button btnguess;

    private int current;
    private int sodi;
    private int countplus;
    private int countminus;
    private TextView tvname;
    private String s;
    private int countguess;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Random random=new Random();
        //sodi= random.nextInt(100);
        sodi=51;
        tvname=findViewById(R.id.tvName);

        btnplus=findViewById(R.id.btnPlus);
        btnminus=findViewById(R.id.btnMinus);
        btnguess=findViewById(R.id.btnGuess);

        tvnum=findViewById(R.id.tvNum);

        btnguess.setOnClickListener(this);
        btnplus.setOnClickListener(this);
        btnminus.setOnClickListener(this);
//        Intent intent=getIntent();
//        s = intent.getStringExtra("name");
        SharedPreferences sharedpref2=getSharedPreferences("Daniel", Context.MODE_PRIVATE);
        s=sharedpref2.getString("username","Name Not Found");
        tvname.setText("welcome "+s);

        countplus = 0;
        countminus = 0;
        countguess=0;


    }

    @Override
    public void onClick(View view) {
        Intent winintent=new Intent(this,WinnerActivity.class);
        winintent.putExtra("name",s);
        winintent.putExtra("tries",(countguess+1));



        if(view.getId()==R.id.btnPlus)
        {
            current=Integer.parseInt(tvnum.getText().toString());
            current++;
            countplus++;
            tvnum.setText(String.valueOf(current));
        }
        else
        {
            if (view.getId()==R.id.btnMinus)
            {
                current=Integer.parseInt(tvnum.getText().toString());
                if (current<=0)
                    Toast.makeText(this,"num cant ne negitive",Toast.LENGTH_LONG).show();
                else
                {
                    current--;
                    countminus++;
                }
                tvnum.setText(String.valueOf(current));
            }
            else{
                if(view.getId()==R.id.btnGuess)
                {
                    countguess++;

                    current=Integer.parseInt(tvnum.getText().toString());
                    if(current==sodi)
                    {

                        winintent.putExtra("cntM",countminus);
                        winintent.putExtra("cntP",countplus);
                        winintent.putExtra("name",s);
                        winintent.putExtra("tries",countguess);
                        startActivity(winintent);
                        finish();
                    }
                    else
                    {
                        if (current>sodi)
                            Toast.makeText(this,"Too Big",Toast.LENGTH_LONG).show();
                        else if (current<sodi)
                            Toast.makeText(this,"Too Small",Toast.LENGTH_LONG).show();
                    }
                }
            }
        }



    }
}