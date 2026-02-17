package com.app.np.EVENTO;

import android.content.Intent;
import android.os.Handler;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ImageButton;

public class MainActivity extends AppCompatActivity {

    DataBaseHelper myDb;

    private ImageButton button;
    private static int SPLASH_TIME_OUT = 1000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        myDb = new DataBaseHelper(this);

        new  Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent  i = new Intent(MainActivity.this,Activity2.class);
                startActivity(i);
                finish();
            }
        },SPLASH_TIME_OUT);


    }

}
