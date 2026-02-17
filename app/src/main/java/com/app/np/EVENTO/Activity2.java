package com.app.np.EVENTO;

        import android.content.Intent;
        import android.graphics.Typeface;
        import android.support.v7.app.AppCompatActivity;
        import android.os.Bundle;
        import android.view.View;
        import android.widget.Button;
        import android.widget.TextView;

public class Activity2 extends AppCompatActivity {


    private Button b;
    private  Button b1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_2);

        //font
        TextView textView = (TextView)findViewById(R.id.customTextView1);
        Typeface font = Typeface.createFromAsset(getAssets(),"fonts/Lobster_1.3.otf");
        textView.setTypeface(font);

        //font
        TextView textView1 = (TextView)findViewById(R.id.customTextView3);
        Typeface font1 = Typeface.createFromAsset(getAssets(),"fonts/Lobster_1.3.otf");
        textView1.setTypeface(font1);

        //font
        TextView textView2 = (TextView)findViewById(R.id.customTextView2);
        Typeface font2 = Typeface.createFromAsset(getAssets(),"fonts/Lobster_1.3.otf");
        textView2.setTypeface(font2);

        /* Intent activity */
        b1= (Button)findViewById(R.id.NEXT2);
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Activity2.this,activity_3.class);
                startActivity(i);}
        });
    }
}
