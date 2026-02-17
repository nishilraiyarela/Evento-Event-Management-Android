package com.app.np.EVENTO;

import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.icu.text.UnicodeSetSpanner;
import android.support.v7.app.AlertDialog;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.ThemedSpinnerAdapter;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import java.sql.BatchUpdateException;
import java.util.ArrayList;

public class manage_SP extends AppCompatActivity {

    Button back;
    DataBaseHelper myDb;
    ArrayList<String> listItem;
    ListView splist;
    ArrayAdapter adapter;
    String str = null;
    public String emailidsp=null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage__sp);

        listItem = new ArrayList<>();

        myDb = new DataBaseHelper(this);

        back = findViewById(R.id.BACK26);
        splist = findViewById(R.id.lv2);

        viewData();

        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(manage_SP.this, HOMEPAGE_ADMIN.class);
                startActivity(i);
            }
        });

        splist.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, final int position, final long id) {

//                String val =(String) parent.getItemAtPosition(position);
//                Toast.makeText(manage_SP.this,val,Toast.LENGTH_LONG).show();

                final AlertDialog.Builder mbuilder = new AlertDialog.Builder(manage_SP.this);
                View mview = getLayoutInflater().inflate(R.layout.spdata_dialog, null);
                Button updateb = mview.findViewById(R.id.btnupdatesp);
                final Button deleteb = mview.findViewById(R.id.btndeletesp);

                updateb.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent i = new Intent(manage_SP.this,update_sp.class);
                        i.putExtra("spemail",emailidsp);
                        Toast.makeText(manage_SP.this,emailidsp,Toast.LENGTH_LONG).show();
                        startActivity(i);

                    }
                });
                mbuilder.setView(mview);
                mbuilder.setCancelable(true);
                AlertDialog dialog = mbuilder.create();
                dialog.show();

                deleteb.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        //Toast.makeText(manage_SP.this, "Data Not Deleted", Toast.LENGTH_LONG).show();
                        //baki
                        final AlertDialog.Builder ubuilder = new AlertDialog.Builder(manage_SP.this);
                        View emview = getLayoutInflater().inflate(R.layout.delete_dialog1,null);
                        EditText mEmail = emview.findViewById(R.id.emailidok);
                        mEmail.setText(emailidsp);
                        mEmail.setEnabled(false);
                        Button okbtn = emview.findViewById(R.id.btnok);

                        okbtn.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                    Integer del_rows = myDb.deleteSPData(emailidsp);
                                    if(del_rows > 0){
                                        Toast.makeText(manage_SP.this, "Data Deleted", Toast.LENGTH_LONG).show();
                                        Intent i = new Intent(manage_SP.this,manage_SP.class);
                                        startActivity(i);
                                    }else {
                                        Toast.makeText(manage_SP.this, "Data Not Deleted", Toast.LENGTH_LONG).show();
                                        Intent i = new Intent(manage_SP.this,manage_SP.class);
                                        startActivity(i);
                                    }
                            }
                        });
                        ubuilder.setView(emview);
                        ubuilder.setCancelable(true);
                        AlertDialog dialog12 = ubuilder.create();
                        dialog12.show();
                    }
                });
            }
        });
    }

    private void viewData() {
        Cursor cursor = myDb.getAllSPData();
        if (cursor.getCount() == 0) {
            Toast.makeText(this, "No Data Found", Toast.LENGTH_LONG).show();
        } else {
            while (cursor.moveToNext()) {
                str = "Email :" + cursor.getString(0) + "\n" + "Name :" + cursor.getString(1) + "\n" + "Contact :" + cursor.getString(2) + "\n" + "City :" + cursor.getString(3) + "\n" + "Password :" + cursor.getString(4) + "\n" +"Service :" +cursor.getString(5);
                listItem.add(str);
                emailidsp = cursor.getString(0);

            }
            adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listItem);
            splist.setAdapter(adapter);

        }
    }
}
