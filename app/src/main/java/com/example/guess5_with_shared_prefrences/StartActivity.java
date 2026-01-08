//package com.example.guess5_with_shared_prefrences;
//
//import android.content.Context;
//import android.content.Intent;
//import android.content.SharedPreferences;
//import android.os.Bundle;
//import android.view.View;
//import android.widget.Button;
//import android.widget.EditText;
//
//import androidx.activity.EdgeToEdge;
//import androidx.appcompat.app.AppCompatActivity;
//import androidx.core.graphics.Insets;
//import androidx.core.view.ViewCompat;
//import androidx.core.view.WindowInsetsCompat;
//
//public class StartActivity extends AppCompatActivity implements View.OnClickListener{
//    private EditText etUser;
//    private Button btnStart;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        EdgeToEdge.enable(this);
//        setContentView(R.layout.activity_start);
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });
//
//        etUser=findViewById(R.id.etUser);
//        btnStart=findViewById(R.id.btnStart);
//        btnStart.setOnClickListener(this);
//
//    }
//    @Override
//    public void onClick(View view){
//        String s= etUser.getText().toString();
//        Intent intent= new Intent(this, MainActivity.class);
////        intent.putExtra("name",s);
//        startActivity(intent);
//        SharedPreferences sharedpref=getSharedPreferences("Daniel", Context.MODE_PRIVATE);
//        SharedPreferences.Editor editor =sharedpref.edit();
//        editor.putString("username",s);
//        editor.apply();
//    }
//}