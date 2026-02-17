package com.app.np.EVENTO;

import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class login_admin extends AppCompatActivity {

    public   Button login,bback;
    public EditText email,pass;
    public String apass= "iamadmin01";
    public String aemail= "nishil.r25@gmail.com";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_admin);

        email = findViewById(R.id.login_email);
        pass = findViewById(R.id.login_password);


        bback = findViewById(R.id.BACK19);
        bback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(login_admin.this,activity_5.class);
                startActivity(i);
            }
        });

        login = findViewById(R.id.loginadmin);
        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!validation1()){
                    return;
                } else {
                    Toast.makeText(getApplicationContext(),"Login Successful",Toast.LENGTH_LONG).show();
                    Intent i = new Intent(login_admin.this, HOMEPAGE_ADMIN.class);
                    startActivity(i);
                }
            }
        });
    }

        public Boolean validation1 () {

        if (email.getText().toString().length() == 0) {
            email.setError("Email not entered");
            return false;
        } else if (!email.getText().toString().matches(String.valueOf(Patterns.EMAIL_ADDRESS))){
            email.setError("Email is Invalid");
            return false;
        } else if (pass.getText().length() == 0) {
            pass.setError("Password must be entered");
            return false;
        } else if (pass.getText().length() < 8) {
            pass.setError("Please enter correct password");
            return false;
        }else if (!pass.getText().toString().equals(apass) | !email.getText().toString().equals(aemail)) {
            pass.setError("Incorrect Email Id or Password");
            return false;
        }
        else{
            return true;
        }
    }


}
