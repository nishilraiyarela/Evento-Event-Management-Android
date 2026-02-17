package com.app.np.EVENTO;

import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class invoice extends AppCompatActivity {

    TextView type,venue,date,total,eq_rates,food_rates,venue_rates,token;
    bookEvent be;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_invoice);

        type = findViewById(R.id.event_type);
        venue = findViewById(R.id.event_venue);
        date = findViewById(R.id.event_date);
        total = findViewById(R.id.textView30);
        eq_rates = findViewById(R.id.equipmentRates);
        food_rates = findViewById(R.id.foodItemRates);
        venue_rates = findViewById(R.id.venueRates);
        token = findViewById(R.id.edttoken);

        Intent i = getIntent();
        String s1 = i.getStringExtra("Venue_rate");
        venue_rates.setText(s1);

        Intent i2 = getIntent();
        String s2 = i2.getStringExtra("Total");
        s2 = s2 + " only";
        total.setText(s2);

        Intent i3 = getIntent();
        String s3 = i3.getStringExtra("Food");
        food_rates.setText(s3);

        Intent i4 = getIntent();
        String s4 = i4.getStringExtra("Equip");
        eq_rates.setText(s4);

        Intent i5 = getIntent();
        String s5 = i5.getStringExtra("Venue");
        venue.setText(s5);

        Intent i6 = getIntent();
        String s6 = i6.getStringExtra("Event");
        type.setText(s6);

        Intent i7 = getIntent();
        String s7 = i7.getStringExtra("Date");
        date.setText(s7);

        Intent i8 = getIntent();
        String s8 = i8.getStringExtra("Token");
        token.setText(s8);
    }
}
