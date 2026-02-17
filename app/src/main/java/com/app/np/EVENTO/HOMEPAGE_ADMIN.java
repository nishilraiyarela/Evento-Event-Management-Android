package com.app.np.EVENTO;

import android.content.Intent;
import android.support.constraint.ConstraintLayout;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class HOMEPAGE_ADMIN extends AppCompatActivity {
    private ConstraintLayout constraintLayout;
    private ConstraintLayout manageuser;
    private ConstraintLayout manageprovider;
    private ConstraintLayout manageevent;
    private ConstraintLayout managepayment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_homepage__admin);

        //logout
        constraintLayout=(ConstraintLayout) findViewById(R.id.const_logoutadmin);
        constraintLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(HOMEPAGE_ADMIN.this,login_admin.class);
                startActivity(i);
            }
        });

        manageuser=(ConstraintLayout) findViewById(R.id.const_muser);
        manageuser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(HOMEPAGE_ADMIN.this,UserData.class);
                startActivity(i);
            }
        });

        manageprovider = findViewById(R.id.const_mprovider);
        manageprovider.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(HOMEPAGE_ADMIN.this,manage_SP.class);
                startActivity(i);
            }
        });

        managepayment = findViewById(R.id.const_mpayment);
        managepayment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(HOMEPAGE_ADMIN.this,update_payment.class);
                startActivity(i);
            }
        });
    }
}
