package com.example.guess5_with_shared_prefrences;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.io.InputStream;

public class Login extends AppCompatActivity implements View.OnClickListener {
    EditText etUser;
    EditText etPass;
    Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUser=findViewById(R.id.etUser);
        etPass=findViewById(R.id.etPass);
        btnLogin=findViewById(R.id.btnLogin);
        btnLogin.setOnClickListener(this);
    }
    public void onClick(View view)  {
        String u=etUser.getText().toString();
        String p=etPass.getText().toString();
        if(checkUser(u,p)==true)
        {
            SharedPreferences sharedpref2=getSharedPreferences("Daniel", Context.MODE_PRIVATE);
            SharedPreferences.Editor editor =sharedpref2.edit();
            editor.putString("username",u);
            editor.apply();
            Intent intent=new Intent(this, MainActivity.class);
            startActivity(intent);
        }
        else {
            Toast.makeText(this,"Wrong username or password",Toast.LENGTH_SHORT).show();}
    }
    private boolean checkUser(String user, String pass)  {
        try{InputStream is =getAssets().open("users.json");
            byte[]data= new byte[is.available()];
            is.read(data);
            is.close();
            JSONObject obj=new JSONObject(new String(data));
            if(obj.has(user)&&obj.getString(user).equals(pass))return true;
            return false;}
        catch (IOException | JSONException e) {
            Log.e("AUTH", "User check failed", e);
            return false;
        }

    }



}