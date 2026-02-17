package com.app.np.EVENTO;

import android.content.Intent;
import android.database.Cursor;
import android.icu.text.UnicodeSetSpanner;
import android.support.v7.app.AlertDialog;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.app.np.EVENTO.HOMEPAGE_ADMIN;
import com.app.np.EVENTO.R;

import java.util.ArrayList;

public class UserData extends AppCompatActivity {

    Button back;
    DataBaseHelper myDb;
    ArrayList<String> listItem;
    ListView userlist;
    ArrayAdapter adapter;
    String str = null;
    String emailid=null;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_data);

        listItem = new ArrayList<>();

        myDb = new DataBaseHelper(this);

        back = findViewById(R.id.BACK21);
        userlist = findViewById(R.id.lv1);

        viewData();

        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(UserData.this, HOMEPAGE_ADMIN.class);
                startActivity(i);
            }
        });

        userlist.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, final int position, long id) {
                final AlertDialog.Builder mbuilder = new AlertDialog.Builder(UserData.this);
                View mview = getLayoutInflater().inflate(R.layout.userdata_dialog, null);
                Button updateb = mview.findViewById(R.id.btnupdate);
                final Button deleteb = mview.findViewById(R.id.btndelete);

                updateb.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                       Intent i = new Intent(UserData.this,updateUser.class);
                       i.putExtra("email",emailid);
                       startActivity(i);
                    }
                });

                deleteb.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        //Toast.makeText(manage_SP.this, "Data Not Deleted", Toast.LENGTH_LONG).show();
                        //baki
                        final AlertDialog.Builder ubuilder = new AlertDialog.Builder(UserData.this);
                        View emview = getLayoutInflater().inflate(R.layout.delete_dialog1,null);
                        EditText mEmail = emview.findViewById(R.id.emailidok);
                        mEmail.setText(emailid);
                        mEmail.setEnabled(false);
                        Button okbtn = emview.findViewById(R.id.btnok);

                        okbtn.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                Integer del_rows = myDb.deleteUData(emailid);
                                if(del_rows > 0){
                                    Toast.makeText(UserData.this, "Data Deleted", Toast.LENGTH_LONG).show();
                                    Intent i = new Intent(UserData.this,UserData.class);
                                    startActivity(i);
                                }else {
                                    Toast.makeText(UserData.this, "Data Not Deleted", Toast.LENGTH_LONG).show();
                                    Intent i = new Intent(UserData.this,UserData.class);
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
                mbuilder.setView(mview);
                mbuilder.setCancelable(true);
                AlertDialog dialog = mbuilder.create();
                dialog.show();
            }
        });
    }

    private void viewData() {
        Cursor cursor = myDb.getAllUData();
        if (cursor.getCount() == 0) {
            Toast.makeText(this, "No Data Found", Toast.LENGTH_LONG).show();
        } else {
            while (cursor.moveToNext()) {
                emailid = cursor.getString(0);
                str = "Email :" + cursor.getString(0) + "\n" + "Name :" + cursor.getString(1) + "\n" + "Contact :" + cursor.getString(2) + "\n" + "City :" + cursor.getString(3) + "\n" + "Password :" + cursor.getString(4) + "\n";
                listItem.add(str);
            }
            adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listItem);
            userlist.setAdapter(adapter);
        }
    }
}
