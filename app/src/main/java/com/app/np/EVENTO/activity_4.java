package com.app.np.EVENTO;

import android.content.Intent;
import android.graphics.Typeface;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class activity_4 extends AppCompatActivity {

    private Button button;
    private  Button button1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_4);

        //font
        TextView textView = (TextView)findViewById(R.id.sp);
        Typeface font = Typeface.createFromAsset(getAssets(),"fonts/Lobster_1.3.otf");
        textView.setTypeface(font);

        //font
        TextView textView1 = (TextView)findViewById(R.id.are);
        Typeface font1 = Typeface.createFromAsset(getAssets(),"fonts/Lobster_1.3.otf");
        textView1.setTypeface(font1);

        //font
        TextView textView2 = (TextView)findViewById(R.id.alsowel);
        Typeface font2 = Typeface.createFromAsset(getAssets(),"fonts/Lobster_1.3.otf");
        textView2.setTypeface(font2);

        button=(Button)findViewById(R.id.BACK4);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(activity_4.this,activity_3.class);
                startActivity(i);
            }
        });

        button1=(Button)findViewById(R.id.NEXT4);
        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i1=new Intent(activity_4.this,activity_5.class);
                startActivity(i1);
            }
        });
    }
}
