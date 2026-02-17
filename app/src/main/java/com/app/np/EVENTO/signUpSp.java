package com.app.np.EVENTO;

import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

public class signUpSp extends AppCompatActivity {

    DataBaseHelper myDb;

    public Button submitsp,cancelsp;
    public EditText emailsp,namesp,contactsp,passsp,cpasssp;
    public Spinner citysp,servicesp;
    public  String selected_service = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up_sp);

        myDb = new DataBaseHelper(this);

        emailsp = findViewById(R.id.signup_emailsp);
        namesp = findViewById(R.id.signup_namesp);
        citysp = findViewById(R.id.signup_citysp);
        servicesp = findViewById(R.id.signup_servicesp);
        contactsp = findViewById(R.id.signup_contactsp);
        passsp = findViewById(R.id.signup_pass1sp);
        cpasssp = findViewById(R.id.signup_pass2sp);
        submitsp = findViewById(R.id.signup_submitsp);
        cancelsp = findViewById(R.id.signup_cancelsp);


        cancelsp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(signUpSp.this, login_sp.class);
                startActivity(i);
            }
        });

        submitsp = findViewById(R.id.signup_submitsp);
        submitsp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!validation()) {
                    return;
                } else {
                    boolean isInserted = myDb.insertSPData(emailsp.getText().toString(),namesp.getText().toString(),contactsp.getText().toString(),citysp.getSelectedItem().toString(),passsp.getText().toString(),servicesp.getSelectedItem().toString());
                if(isInserted){
                    Toast.makeText(getApplicationContext(),"Registered",Toast.LENGTH_LONG).show();
                    Intent i = new Intent(signUpSp.this, login_sp.class);
                    startActivity(i);
                }
                else {
                    Toast.makeText(signUpSp.this,"Data is not Saved , Try again ",Toast.LENGTH_LONG).show();
                }}
            }
        });
    }
//emailsp
    public Boolean validation () {

        if (emailsp.getText().toString().length() == 0) {
            emailsp.setError("Email Must be Entered");
            return false;
        } else if (!emailsp.getText().toString().matches(String.valueOf(Patterns.EMAIL_ADDRESS))) {
            emailsp.setError("Email is Invalid");
            return false;
        } else if (namesp.getText().toString().length() == 0) {
            namesp.setError("Name must be entered");
            return false;
        } else if (!namesp.getText().toString().matches("^[a-zA-Z\\s]+$")) {
            Toast.makeText(signUpSp.this, "Name Can't Contain Number", Toast.LENGTH_LONG).show();
            return false;
        } else if (contactsp.getText().toString().length() == 0) {
            contactsp.setError("Contact number must be entered");
            return false;
        } else if (!contactsp.getText().toString().matches("[0-9]{10}")) {
            contactsp.setError("Contact Is Invalid");
            return false;
        } else if (citysp.getSelectedItem().equals("--Select--")) {
            Toast.makeText(signUpSp.this,"Please Select Your City",Toast.LENGTH_LONG).show();
            return false;
        } else if (servicesp.getSelectedItem().equals("--Select--")) {
            Toast.makeText(signUpSp.this,"Please Select Service to Provide",Toast.LENGTH_LONG).show();
            return false;
        }else if(selected_service == "--Select--"){
            Toast.makeText(signUpSp.this,"Please Select Service to Provide",Toast.LENGTH_LONG).show();
            return false;
        }   else if (passsp.getText().length() == 0) {
            passsp.setError("Password must be entered");
            return false;
        } else if (passsp.getText().length() < 8) {
            passsp.setError("select your password of more than 8 letter");
            return false;
        }
        else if(cpasssp.getText().length()==0) {
            cpasssp.setError("Confirm password must be entered");
            return false;
        }
        else if(!cpasssp.getText().toString().equals( passsp.getText().toString())) {
            cpasssp.setError("Passwords don't match");
            return false;
        }
        else{
            return true;
        }
    }
}

