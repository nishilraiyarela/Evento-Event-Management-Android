package com.app.np.EVENTO;

import android.content.Intent;
import android.graphics.Typeface;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class activity_5 extends AppCompatActivity {

    private Button button,button1,button2,back;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_5);

        //font
        TextView textView = (TextView)findViewById(R.id.events3);
        Typeface font = Typeface.createFromAsset(getAssets(),"fonts/Lobster_1.3.otf");
        textView.setTypeface(font);

        button=(Button)findViewById(R.id.btn_user);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(activity_5.this,activity_login.class);
                startActivity(i);
            }
        });

        button1=(Button)findViewById(R.id.btn_sp);
        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i1=new Intent(activity_5.this,login_sp.class);
                startActivity(i1);
            }
        });

        button2=(Button)findViewById(R.id.btn_admin);
        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i1=new Intent(activity_5.this,login_admin.class);
                startActivity(i1);
            }
        });

        back=(Button)findViewById(R.id.BACK16);
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(activity_5.this,activity_4.class);
                startActivity(i);
            }
        });
    }
}
