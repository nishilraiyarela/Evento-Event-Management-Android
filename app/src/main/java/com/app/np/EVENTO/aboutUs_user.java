package com.app.np.EVENTO;

import android.content.Intent;
import android.graphics.Typeface;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class aboutUs_user extends AppCompatActivity {

    private  Button button;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about_us_user);

        button=(Button)findViewById(R.id.BACK6);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(aboutUs_user.this, activity_homepage_user.class);
                startActivity(i);
            }
        });

        TextView textView = (TextView)findViewById(R.id.customTextView1);
        Typeface font = Typeface.createFromAsset(getAssets(),"fonts/Lobster_1.3.otf");
        textView.setTypeface(font);

        TextView textView1=(TextView)findViewById(R.id.msg_window);

    }
}
