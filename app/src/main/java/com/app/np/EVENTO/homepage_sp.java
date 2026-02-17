package com.app.np.EVENTO;

import android.content.Intent;
import android.support.constraint.ConstraintLayout;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;

public class homepage_sp extends AppCompatActivity {

    private ConstraintLayout constraintLayout;
    private ConstraintLayout constraintLayout1;
    private ConstraintLayout constraintLayout2;
    private ConstraintLayout constraintLayout3;
    private ConstraintLayout constraintLayout4;
    private ConstraintLayout constraintLayout5;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_homepage_sp);

        //logout
        constraintLayout=(ConstraintLayout) findViewById(R.id.const_logout);
        constraintLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(homepage_sp.this,login_sp.class);
                startActivity(i);
            }
        });


        //why evento
        constraintLayout1=(ConstraintLayout) findViewById(R.id.const_whyEvento);
        constraintLayout1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(homepage_sp.this, whyEvento_sp.class);
                startActivity(i);
            }
        });


        //contact us
        constraintLayout3=(ConstraintLayout) findViewById(R.id.const_contactUs);
        constraintLayout3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(homepage_sp.this, contact_Us_sp.class);
                startActivity(i);
            }
        });

        //provide service
        constraintLayout3=(ConstraintLayout) findViewById(R.id.const_aboutussp);
        constraintLayout3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(homepage_sp.this,about_us_sp.class);
                startActivity(i);
            }
        });

        //Cancel service
        constraintLayout3=(ConstraintLayout) findViewById(R.id.const_gallerysp);
        constraintLayout3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(homepage_sp.this, gallery_sp.class);
                startActivity(i);
            }
        });
    }
}
