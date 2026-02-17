package com.app.np.EVENTO;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.provider.ContactsContract;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import java.io.BufferedOutputStream;

public class activity_login extends AppCompatActivity {

    private Button button;
    private Button login, bback;
    public EditText email, pass;
    DataBaseHelper helper;
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        email = findViewById(R.id.login_email);
        pass = findViewById(R.id.login_password);
        helper = new DataBaseHelper(activity_login.this);
        db = helper.getWritableDatabase();

        button = (Button) findViewById(R.id.btn_register);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(activity_login.this, signup_user.class);
                startActivity(i);
            }
        });

        bback = findViewById(R.id.BACK17);
        bback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(activity_login.this, activity_5.class);
                startActivity(i);
            }
        });

        login = findViewById(R.id.loginuser);
        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                if (!validation1()){
//                    return;
//                } else {
                final String Email = email.getText().toString();
                final String Password = pass.getText().toString();
                Cursor c = db.rawQuery("select * from user_table where email='" + email.getText().toString() + "'", null);
                int indexpass = c.getColumnIndex("password");
                int indexemail = c.getColumnIndex("email");
                String p;
                String e;


                //hve tu kai kar nai..ahi hang thay 6..
                //saru
                if(c.moveToFirst()) {
                    do {
                        p = c.getString(indexpass);
                        e = c.getString(indexemail);

                    } while (c.moveToNext());
                    //Toast.makeText(activity_login.this, e, Toast.LENGTH_SHORT).show();
                    //c.close();

                    if (p.equals(Password)) {


                        Toast.makeText(activity_login.this, "login successfully", Toast.LENGTH_SHORT).show();
                        Intent i = new Intent(activity_login.this, activity_homepage_user.class);
                        i.putExtra("A", email.getText().toString());
                        startActivity(i);

                    } else {
                        Toast.makeText(activity_login.this, "Wrong Password", Toast.LENGTH_SHORT).show();
                    }
                }
                else
                {
                    Toast.makeText(activity_login.this, "Invalid Emial", Toast.LENGTH_SHORT).show();
                }


//                if (!email.getText().toString().equals(e)) {
//                    if (!pass.getText().toString().equals(p)) {
//                        Toast.makeText(activity_login.this, "login failed", Toast.LENGTH_SHORT).show();
//                        Intent i = new Intent(activity_login.this, activity_homepage_user.class);
//                        startActivity(i);
//                    }
//
//                }



           }

            public Boolean validation1() {

                if (email.getText().toString().length() == 0) {
                    email.setError("Email not entered");
                    return false;
                } else if (!email.getText().toString().matches(String.valueOf(Patterns.EMAIL_ADDRESS))) {
                    email.setError("Email is Invalid");
                    return false;
                } else if (pass.getText().length() == 0) {
                    pass.setError("Password must be entered");
                    return false;
                } else if (pass.getText().length() < 8) {
                    pass.setError("Please enter correct password");
                    return false;
                } else if (pass.getText().length() < 8) {
                    return false;
                } else {
                    return true;
                }
            }

        });
    }
}
