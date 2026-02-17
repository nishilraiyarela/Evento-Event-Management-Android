package com.app.np.EVENTO;

import android.content.Intent;
import android.support.constraint.ConstraintLayout;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

public class activity_homepage_user extends AppCompatActivity {

    private ConstraintLayout constraintLayout;
    private ConstraintLayout constraintLayout1;
    private ConstraintLayout constraintLayout2;
    private ConstraintLayout constraintLayout3;
    private ConstraintLayout constraintLayout4;
    private ConstraintLayout constraintLayout5;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_homepage_user);


        final String email = getIntent().getExtras().getString("A");


        //logout
        constraintLayout=(ConstraintLayout) findViewById(R.id.const_logout);
        constraintLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(activity_homepage_user.this,activity_login.class);
                startActivity(i);
            }
        });

        //why evento
        constraintLayout1=(ConstraintLayout) findViewById(R.id.const_whyEvento);
        constraintLayout1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(activity_homepage_user.this, whyEvento_user.class);
                startActivity(i);
            }
        });

        //about us
        constraintLayout2=(ConstraintLayout) findViewById(R.id.const_aboutUs);
        constraintLayout2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(activity_homepage_user.this, aboutUs_user.class);
                startActivity(i);
            }
        });

        //contact us
        constraintLayout3=(ConstraintLayout) findViewById(R.id.const_contactUs);
        constraintLayout3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(activity_homepage_user.this, contactUs_user.class);
                startActivity(i);
            }
        });

        //event list
        constraintLayout4=(ConstraintLayout) findViewById(R.id.const_events);
        constraintLayout4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(activity_homepage_user.this, sub_menu_drawer.class);
                i.putExtra("B",email);
                startActivity(i);
            }
        });

        //gallery
        constraintLayout5=(ConstraintLayout) findViewById(R.id.const_gallery);
        constraintLayout5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(activity_homepage_user.this, Gallery_user.class);
                startActivity(i);
            }
        });


    }
}
