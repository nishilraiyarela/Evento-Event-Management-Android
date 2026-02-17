package com.app.np.EVENTO;


import android.app.Activity;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.icu.text.UnicodeSetSpanner;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RelativeLayout;
import android.widget.Spinner;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.widget.DatePicker;
import android.app.DialogFragment;
import android.widget.TextView;
import android.widget.Toast;

import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;



public class bookEvent extends Activity implements AdapterView.OnItemSelectedListener  {

    public TextView tv;
    private Button cancelevent,bookevent;
    private CheckBox brunch,buffet,desserts,dinner,drinks,fruits,icecream,lunch;
    private  CheckBox dj,speakers,lightning,stage;
    public TextView amount;
    Integer venu_amout=0;
    Double token = null;
    String token1 = null;
    Integer food_amount = 0;
    Integer equi_amount = 0;
   String res,status="pending";
    SQLiteDatabase db;
    DataBaseHelper myhelper;

    //
    public Integer sum = 0;
    public String slescted_venue=null;
    public String selected_date=null;
    public String Selected_event=null;
    public String default_status="Pending";
    public String Selected_email=null;

    String query;
    String table_name;
    String table_cno;
    int index_name;
    int index_contact;

    int i_type,i_venue,i_name,i_contact,i_date,i_email;
    String t_type,t_venue,t_name,t_email,t_contact,t_date;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_event);

        amount = findViewById(R.id.amt);
        tv = findViewById(R.id.tv);

        Selected_email = getIntent().getExtras().getString("C");

        brunch =findViewById(R.id.ch_brunch);
        buffet =findViewById(R.id.ch_buffet);
        desserts = findViewById(R.id.ch_dessets);
        dinner = findViewById(R.id.ch_dinner);
        drinks = findViewById(R.id.ch_drinks);
        fruits = findViewById(R.id.ch_fruits);
        icecream = findViewById(R.id.ch_icecream);
        lunch = findViewById(R.id.ch_lunch);

        dj = findViewById(R.id.ch_dj);
        speakers = findViewById(R.id.ch_speakers);
        lightning = findViewById(R.id.ch_lightning);
        stage =findViewById(R.id.ch_stage);

        myhelper =  new DataBaseHelper(this);
        db = myhelper.getWritableDatabase();
        //Toast.makeText(this,Selected_email,Toast.LENGTH_LONG).show();
        Cursor cursor = db.rawQuery(" select name,contact from user_table where email='"+Selected_email+"'",null);
        if(cursor!=null)
        {
             index_name=cursor.getColumnIndex("name");
             index_contact=cursor.getColumnIndex("contact");
            cursor.moveToFirst();
                do{
                    table_name = cursor.getString(index_name);
                    table_cno = cursor.getString(index_contact);
                }while (cursor.moveToNext());
//                Toast.makeText(this,table_name+ "\n"+table_cno,Toast.LENGTH_LONG).show();
            cursor.close();
        }
        //Checkbox evemts for billing

        brunch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(brunch.isChecked()) {
                    sum += 850;
                    food_amount += 850;
                    amount.setText("Total Payable Amount: ₹ " + sum);
                }
                else {
                    sum -= 850;
                    food_amount -= 850;
                    amount.setText("Total Payable Amount: ₹ " + sum);
                }
            }
        });

        buffet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(buffet.isChecked()){
                    sum += 700;
                    food_amount += 700;
                    amount.setText("Total Payable Amount: ₹ " + sum);
                }
                else {
                    sum -= 700;
                    food_amount -= 700;
                    amount.setText("Total Payable Amount: ₹ " + sum);
                }
            }
        });

        desserts.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(desserts.isChecked()){
                    sum += 80;
                    food_amount += 80;
                    amount.setText("Total Payable Amount: ₹ " + sum);
                }
                else {
                    sum -= 80;
                    food_amount -= 80;
                    amount.setText("Total Payable Amount: ₹ " + sum);
                }
            }
        });

        dinner.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(dinner.isChecked()){
                    sum += 1000;
                    food_amount += 1000;
                    amount.setText("Total Payable Amount: ₹ " + sum);
                }
                else {
                    sum -= 1000;
                    food_amount -= 1000;
                    amount.setText("Total Payable Amount: ₹ " + sum);
                }
            }
        });

        drinks.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(drinks.isChecked()){
                    sum += 50;
                    food_amount += 50;
                    amount.setText("Total Payable Amount: ₹ " + sum);
                }
                else {
                    sum -= 50;
                    food_amount -= 50;
                    amount.setText("Total Payable Amount: ₹ " + sum);
                }
            }
        });

        fruits.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(fruits.isChecked()){
                    sum += 150;
                    food_amount += 150;
                    amount.setText("Total Payable Amount: ₹ " + sum);
                }
                else {
                    sum -= 150;
                    food_amount -= 150;
                    amount.setText("Total Payable Amount: ₹ " + sum);
                }
            }
        });

        icecream.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(icecream.isChecked()){
                    sum += 250;
                    food_amount += 250;
                    amount.setText("Total Payable Amount: ₹ " + sum);
                }
                else {
                    sum -= 250;
                    food_amount -= 250;
                    amount.setText("Total Payable Amount: ₹ " + sum);
                }
            }
        });

        lunch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(lunch.isChecked()){
                    sum += 750;
                    food_amount += 750;
                    amount.setText("Total Payable Amount: ₹ " + sum);
                }
                else {
                    sum -= 750;
                    food_amount -= 750;
                    amount.setText("Total Payable Amount: ₹ " + sum);
                }
            }
        });

        dj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(dj.isChecked()){
                    sum += 2500;
                    equi_amount += 2500;
                    amount.setText("Total Payable Amount: ₹ " + sum);
                }
                else {
                    sum -= 2500;
                    equi_amount -= 2500;
                    amount.setText("Total Payable Amount: ₹ " + sum);
                }
            }
        });

        lightning.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(lightning.isChecked()){
                    sum += 800;
                    equi_amount += 800;
                    amount.setText("Total Payable Amount: ₹ " + sum);
                }
                else {
                    sum -= 800;
                    equi_amount -= 800;
                    amount.setText("Total Payable Amount: ₹ " + sum);
                }
            }
        });

        speakers.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(speakers.isChecked()){
                    sum += 2000;
                    equi_amount += 2000;
                    amount.setText("Total Payable Amount: ₹ " + sum);
                }
                else {
                    sum -= 2000;
                    equi_amount -= 2000;
                    amount.setText("Total Payable Amount: ₹ " + sum);
                }
            }
        });

        stage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(stage.isChecked()){
                    sum += 10000;
                    equi_amount += 10000;
                    amount.setText("Total Payable Amount: ₹ " + sum);
                }
                else {
                    sum -= 10000;
                    equi_amount -= 10000;
                    amount.setText("Total Payable Amount: ₹ " + sum);
                }
            }
        });
        
        final RelativeLayout rl = (RelativeLayout) findViewById(R.id.r1);
        Button btn = findViewById(R.id.btn);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DialogFragment dFragment = new DatePickerFragment();
                dFragment.show(getFragmentManager(), "Date Picker");
            }
        });

        //select event

        Spinner spinner = findViewById(R.id.select_event);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,R.array.event_type,android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
        spinner.setOnItemSelectedListener(this);



        //select venue

        Spinner spinner1 = findViewById(R.id.select_venue);

        List<String> catagories= new ArrayList<>();
        catagories.add(0,"--Choose Venue--");
        catagories.add("Hard Rock Cafe");
        catagories.add("Cafe Exotica");
        catagories.add("The Grand Hotel");
        catagories.add("City Point");
        catagories.add("Shivshanti Resort");
        catagories.add("Bluehole");
        catagories.add("Townhall");
        catagories.add("Madhuban Resort");
        catagories.add("Paradise Lake");
        catagories.add("Silverstar Hotel");

        ArrayAdapter<String> dataAdapter;
        dataAdapter = new ArrayAdapter(this,android.R.layout.simple_spinner_item,catagories);
        dataAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner1.setAdapter(dataAdapter);

        spinner1.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if(parent.getItemAtPosition(position).equals("Hard Rock Cafe")){
                    String item = parent.getItemAtPosition(position).toString();

                    sum += 50000-venu_amout;
                    venu_amout=50000;
                    amount.setText("Total Payable Amount: ₹ " + sum);
                    slescted_venue="Hard Rock Cafe";
                }
                else if(parent.getItemAtPosition(position).equals("--Choose Venue--")){
                    String item = parent.getItemAtPosition(position).toString();
                    sum += 0-venu_amout;
                    venu_amout=0;
                    amount.setText("Total Payable Amount: ₹ " + sum);
                }
                else if(parent.getItemAtPosition(position).equals("Cafe Exotica")){
                    String item = parent.getItemAtPosition(position).toString();
                    sum += 25000-venu_amout;
                    venu_amout=25000;
                    amount.setText("Total Payable Amount: ₹ " + sum);
                    slescted_venue="Cafe Exotica";
                }
                else if(parent.getItemAtPosition(position).equals("The Grand Hotel")){
                    String item = parent.getItemAtPosition(position).toString();
                    sum += 20000-venu_amout;
                    venu_amout=20000;
                    amount.setText("Total Payable Amount: ₹ " + sum);
                    slescted_venue="The Grand Hotel";
                }
                else if(parent.getItemAtPosition(position).equals("City Point")){
                    String item = parent.getItemAtPosition(position).toString();
                    sum += 42000-venu_amout;
                    venu_amout=42000;
                    amount.setText("Total Payable Amount: ₹ " + sum);
                    slescted_venue="City Point";
                }
                else if(parent.getItemAtPosition(position).equals("Shivshanti Resort")){
                    String item = parent.getItemAtPosition(position).toString();
                    sum += 31000-venu_amout;
                    venu_amout=31000;;
                    amount.setText("Total Payable Amount: ₹ " + sum);
                    slescted_venue="Shivshanti Resort";
                }
                else if(parent.getItemAtPosition(position).equals("Bluehole")){
                    String item = parent.getItemAtPosition(position).toString();
                    sum += 19000-venu_amout;
                    venu_amout=19000;
                    amount.setText("Total Payable Amount: ₹ " + sum);
                    slescted_venue="Bluehole";
                }
                else if(parent.getItemAtPosition(position).equals("Townhall")){
                    String item = parent.getItemAtPosition(position).toString();
                    sum += 37000-venu_amout;
                    venu_amout=37000;
                    amount.setText("Total Payable Amount: ₹ " + sum);
                    slescted_venue="Townhall";
                }
                else if(parent.getItemAtPosition(position).equals("Madhuban Resort")){
                    String item = parent.getItemAtPosition(position).toString();
                    sum += 21000-venu_amout;
                    venu_amout=21000;
                    amount.setText("Total Payable Amount: ₹ " + sum);
                    slescted_venue="Madhuban Resort";
                }
                else if(parent.getItemAtPosition(position).equals("Paradise Lake")){
                    String item = parent.getItemAtPosition(position).toString();
                    sum += 37000-venu_amout;
                    venu_amout=37000;
                    amount.setText("Total Payable Amount: ₹ " + sum);
                    slescted_venue="Paradise Lake";
                }
                else if (parent.getItemAtPosition(position).equals("Silverstar Hotel")){
                    String item = parent.getItemAtPosition(position).toString();
                    sum += 20000-venu_amout;
                    venu_amout=20000;
                    amount.setText("Total Payable Amount: ₹ " + sum);
                    slescted_venue="Silverstar Hotel";
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        //select guests

        Spinner spinner2 = findViewById(R.id.select_guests);
        ArrayAdapter<CharSequence> adapter2 = ArrayAdapter.createFromResource(this,R.array.NoOfGuest,android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner2.setAdapter(adapter2);
        spinner2.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                switch (position){
                    case 1:
                        if(parent.getItemAtPosition(position).equals("0-100")){
                            sum=sum-food_amount+food_amount;
                            amount.setText("Total Payable Amount: ₹ " + sum);
                            break;
                        }

                    case 2:
                        if(parent.getItemAtPosition(position).equals("100-199")){
                            sum=sum-food_amount+food_amount*2;
                            amount.setText("Total Payable Amount: ₹ " + sum);
                            break;
                        }
                    case 3:
                        if(parent.getItemAtPosition(position).equals("200-499")){
                            sum=sum-food_amount+food_amount*3;
                            amount.setText("Total Payable Amount: ₹ " + sum);
                            break;
                        }
                    case 4:
                        if(parent.getItemAtPosition(position).equals("500-999")){
                            sum=sum-food_amount+food_amount*4;
                            amount.setText("Total Payable Amount: ₹ " + sum);
                            break;
                        }
                    case 5:
                        if(parent.getItemAtPosition(position).equals("1000-1999")){
                            sum=sum-food_amount+food_amount*5;
                            amount.setText("Total Payable Amount: ₹ " + sum);
                            break;
                        }
                    case 6:
                        if(parent.getItemAtPosition(position).equals("2000+")){
                            sum=sum-food_amount+food_amount*6;
                            amount.setText("Total Payable Amount: ₹ " + sum);
                            break;
                        }
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        cancelevent = findViewById(R.id.BtnCancelEvent);
        cancelevent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //String result="Type"+"\n";
                Cursor c = db.rawQuery(" select * from event_table where email='"+Selected_email+"'",null);
                if(c!=null)
                {
                    i_type=c.getColumnIndex("event_type");
                    i_venue=c.getColumnIndex("venue");
                    i_email=c.getColumnIndex("email");
                    i_name=c.getColumnIndex("name");
                    i_contact=c.getColumnIndex("contact");
                    i_date=c.getColumnIndex("date");
                    c.moveToFirst();
                    do{
                        t_type = c.getString(i_type);
                        t_venue = c.getString(i_venue);
                        t_email = c.getString(i_email);
                        t_name = c.getString(i_name);
                        t_contact = c.getString(i_contact);
                        t_date = c.getString(i_date);
                    }while (c.moveToNext());
                    //result=result+t_type;
                   Toast.makeText(bookEvent.this,t_type+"\n"+t_venue+"\n"+t_email+"\n"+t_name+"\n"+t_contact+"\n"+t_date ,Toast.LENGTH_LONG).show();
                    c.close();
                }
            }
        });

        bookevent = findViewById(R.id.BtnBookEvent);
        bookevent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                token = sum * 0.4;
                token1 = token.toString();

                selected_date = tv.getText().toString();

                Intent i = new Intent(bookEvent.this,invoice.class);
                i.putExtra("Venue",slescted_venue);
                i.putExtra("Food",food_amount.toString());
                i.putExtra("Total",sum.toString());
                i.putExtra("Equip",equi_amount.toString());
                i.putExtra("Venue_rate",venu_amout.toString());
                i.putExtra("Event",Selected_event);
                i.putExtra("Date",selected_date);
                i.putExtra("Token",token1);
                startActivity(i);

                String query= "insert into event_table(event_type,venue,date,email,name,contact,payment_status,amount,token) values ('"+Selected_event+"','"+slescted_venue+"','"+selected_date+"','"+Selected_email+"','"+table_name+"','"+table_cno+"','"+status+"',"+sum+","+token1+")";
               db.execSQL(query);
                Toast.makeText(bookEvent.this,Selected_event+"\n"+slescted_venue+"\n"+Selected_email+"\n"+table_name+"\n"+table_cno+"\n"+selected_date, Toast.LENGTH_LONG).show();
            }
        });
    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        Selected_event = parent.getItemAtPosition(position).toString();
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }


    public static class DatePickerFragment extends DialogFragment implements DatePickerDialog.OnDateSetListener{

        @Override
        public Dialog onCreateDialog(Bundle savedInstanceState){
            final Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog dpd = new DatePickerDialog(getActivity(),
                    AlertDialog.THEME_HOLO_LIGHT,this,year,month,day);
            calendar.add(Calendar.DATE, 120);
            dpd.getDatePicker().setMaxDate(calendar.getTimeInMillis());
            calendar.add(Calendar.DATE, -90);
            dpd.getDatePicker().setMinDate(calendar.getTimeInMillis());
            return  dpd;
        }

        public void onDateSet(DatePicker view, int year, int month, int day){
            TextView tv = (TextView) getActivity().findViewById(R.id.tv);
            Calendar cal = Calendar.getInstance();
            cal.setTimeInMillis(0);
            cal.set(year, month, day, 0, 0, 0);
            Date chosenDate = cal.getTime();
            DateFormat df = DateFormat.getDateInstance(DateFormat.MEDIUM, Locale.US);
            String formattedDate = df.format(chosenDate);
            tv.setText(formattedDate);
        }
    }
}
