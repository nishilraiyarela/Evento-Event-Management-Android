package com.app.np.EVENTO;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.net.Uri;
import android.support.annotation.NonNull;
import android.support.v4.app.ActivityCompat;
import android.support.v4.content.ContextCompat;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

public class contactUs_user extends AppCompatActivity {

    private static final int REQUEST_CALL = 1;

    private  Button button;
    ImageButton email,call;
    TextView emailaddress,callnumber;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact_us_user);

        button=(Button)findViewById(R.id.BACK7);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(contactUs_user.this, activity_homepage_user.class);
                startActivity(i);
            }
        });

        email=findViewById(R.id.emailbtn);
        call=findViewById(R.id.callbtn);
        emailaddress=findViewById(R.id.emailtxt);
        callnumber=findViewById(R.id.calltxt1);

        email.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendMail();
            }
        });

        call.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                makephonecall();
            }
        });

        TextView textView = (TextView)findViewById(R.id.customTextView1);
        Typeface font = Typeface.createFromAsset(getAssets(),"fonts/Lobster_1.3.otf");
        textView.setTypeface(font);
    }

    private void makephonecall(){
        String number = callnumber.getText().toString();
        if(ContextCompat.checkSelfPermission(contactUs_user.this,
                Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED){
            ActivityCompat.requestPermissions(contactUs_user.this,
                    new String[]{Manifest.permission.CALL_PHONE}, REQUEST_CALL);
        }else {
            String dial = "tel:" + number;
            startActivity(new Intent(Intent.ACTION_CALL, Uri.parse(dial)));
        }
    }

    private void sendMail(){
        String id = emailaddress.getText().toString();
        String[] recipants = id.split(";");
//        id = "evento@gmail.com";
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.putExtra(Intent.EXTRA_EMAIL,recipants);
        intent.setType("message/rfc822");
        startActivity(Intent.createChooser(intent,"Select your E-mail app"));
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        if(requestCode == REQUEST_CALL){
            if(grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED){
                makephonecall();
            }else{
                Toast.makeText(this , "Permission Denied",Toast.LENGTH_SHORT).show();
            }
        }
    }
}
