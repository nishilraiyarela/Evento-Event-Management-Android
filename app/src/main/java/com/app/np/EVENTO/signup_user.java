package com.app.np.EVENTO;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;


public class signup_user extends Activity {

    DataBaseHelper myDb;

    public Button submit,cancel;
    public EditText email,name,contact,pass,cpass;
    public Spinner city;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup_user);

        myDb = new DataBaseHelper(this);

        email = findViewById(R.id.signup_email);
        name = findViewById(R.id.signup_name);
        city = findViewById(R.id.signup_city);
        contact = findViewById(R.id.signup_contact);
        pass = findViewById(R.id.signup_pass1);
        cpass = findViewById(R.id.signup_pass2);
        submit = findViewById(R.id.signup_submit);
        cancel = findViewById(R.id.signup_cancel);

        cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(signup_user.this, activity_login.class);
                startActivity(i);
            }
        });

        submit = findViewById(R.id.signup_submit);
        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!validation()) {
                    return;
                } else {
                    boolean isInserted = myDb.insertUData(email.getText().toString(),name.getText().toString(),contact.getText().toString(),city.getSelectedItem().toString(),pass.getText().toString());
                    if(isInserted){
                        Toast.makeText(getApplicationContext(),"User Registered",Toast.LENGTH_LONG).show();
                        Intent i = new Intent(signup_user.this, activity_login.class);
                        startActivity(i);
                    }
                    else {
                        Toast.makeText(signup_user.this,"Data is not Saved , Try again ",Toast.LENGTH_LONG).show();
                    }}
            }
        });
    }

    public Boolean validation () {

        if (email.getText().toString().length() == 0) {
            email.setError("Email Must be Entered");
            return false;
        } else if (!email.getText().toString().matches(String.valueOf(Patterns.EMAIL_ADDRESS))) {
            email.setError("Email is Invalid");
            return false;
        } else if (name.getText().toString().length() == 0) {
            name.setError("Name must be entered");
            return false;
        } else if (!name.getText().toString().matches("^[a-zA-Z\\s]+$")) {
            Toast.makeText(signup_user.this, "Name Can't Contain Number", Toast.LENGTH_LONG).show();
            return false;
        } else if (contact.getText().toString().length() == 0) {
            contact.setError("Contact number must be entered");
            return false;
        } else if (!contact.getText().toString().matches("[0-9]{10}")) {
            contact.setError("Contact Is Invalid");
            return false;
        }
        else if (city.getSelectedItem().equals("--Select--")) {
            Toast.makeText(signup_user.this,"Please Select Your City",Toast.LENGTH_LONG).show();
            return false;
        } else if (pass.getText().length() == 0) {
            pass.setError("Password must be entered");
            return false;
        } else if (pass.getText().length() < 8) {
            pass.setError("select your password of more than 8 letter");
            return false;
        }
        else if(cpass.getText().length()==0) {
            cpass.setError("Confirm password must be entered");
            return false;
        }
        else if(!cpass.getText().toString().equals( pass.getText().toString())) {
            cpass.setError("Passwords don't match");
            return false;
        }
        else{
            return true;
        }
    }
}


