package com.app.np.EVENTO;

import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Typeface;
import android.service.autofill.TextValueSanitizer;
import android.support.v7.app.AlertDialog;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

public class cancel_event extends AppCompatActivity implements View.OnClickListener {

    Button back;
    SQLiteDatabase db;
    DataBaseHelper myhelper;
    TextView tv;
    int eindex,nameindex,dindex,emailindex,vindex,cindex,sindex,aindex;
    String event,name,date,email,venue,contact,result,status,amount;
    String myemail;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cancel_event);

        myemail=getIntent().getExtras().getString("D");

        back = findViewById(R.id.btnback);
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent i = new Intent(cancel_event.this,activity_homepage_user.class);
                startActivity(i);

            }
        });

        //font
        TextView textView = (TextView)findViewById(R.id.customTextView);
        Typeface font = Typeface.createFromAsset(getAssets(),"fonts/Lobster_1.3.otf");
        textView.setTypeface(font);


       // String result="Event Type \n Name \n Date \n Email \n Venue \n Contact";
        myhelper =  new DataBaseHelper(this);
        db = myhelper.getWritableDatabase();
        tv=findViewById(R.id.tv_dataviewuser);
        tv.setOnClickListener(this);

        Cursor c=db.rawQuery("select * from event_table where email='"+myemail+"' ",null);
        if(c!=null)
        {
           eindex=c.getColumnIndex("event_type");
           nameindex=c.getColumnIndex("name");
           dindex=c.getColumnIndex("date");
           emailindex=c.getColumnIndex("email");
           vindex=c.getColumnIndex("venue");
           cindex=c.getColumnIndex("contact");
           sindex=c.getColumnIndex("payment_status");
            aindex=c.getColumnIndex("amount");

           if(c.moveToFirst())
           {
               do {

                   event=c.getString(eindex);
                   name=c.getString(nameindex);
                   date=c.getString(dindex);
                   email=c.getString(emailindex);
                   venue=c.getString(vindex);
                   contact=c.getString(cindex);
                   status=c.getString(sindex);
                   amount=c.getString(aindex);
               }while (c.moveToNext());

               result="Event Type : "+"\t\t"+event+"\n"+"Name : "+"\t\t"+name+"\n"+"Date : "+"\t\t\t"+date+"\n"+"Email : "+"\t\t\t"+email+"\n"+"Venue : "+"\t\t\t"+venue+"\n"+"conatct : "+"\t\t"+contact+"\n"+"Status : "+"\t\t\t"+status+"\n"+"Amount : "+"\t\t\t"+amount;
               tv.setText(result);
               // Toast.makeText(cancel_event.this, event+"\n"+name+"\n"+date+"\n"+email+"\n"+venue+"\n"+contact, Toast.LENGTH_LONG).show();
           }
        }
    }

    @Override
    public void onClick(View v)
    {
        AlertDialog.Builder builder=new AlertDialog.Builder(this);

        builder.setMessage("Are you sure you want to delete this Event");
        builder.setCancelable(true);
        builder.setPositiveButton("YES", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which)
            {
                String query = "delete from event_table where email='"+myemail+"'";
                db.execSQL(query);
                Toast.makeText(cancel_event.this, "event deleted successfully", Toast.LENGTH_LONG).show();
            }
        });


        builder.setNegativeButton("NO", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which)
            {

                Toast.makeText(cancel_event.this, "event not deleted", Toast.LENGTH_LONG).show();
            }
        });

        AlertDialog alert=builder.create();
        alert.show();

        //and mobile ,ma run thai>??eto hve jode besie tyare khbar pade
    }
}
