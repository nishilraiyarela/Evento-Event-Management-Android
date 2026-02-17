package com.app.np.EVENTO;

import android.content.Intent;
import android.icu.text.UnicodeSetSpanner;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TimePicker;
import android.widget.Toast;

public class updateUser extends AppCompatActivity {

    DataBaseHelper myDb;
    EditText uemail,uname,ucontact,upassword;
    Spinner ucity;
    Button updatebtn;
    Button cancel;
    String email;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_user);

        myDb = new DataBaseHelper(this);
        uemail = findViewById(R.id.update_uemail);
        uemail.setEnabled(false);
        uname = findViewById(R.id.update_uname);
        ucontact = findViewById(R.id.update_ucontact);
        ucity = findViewById(R.id.update_ucity);
        upassword = findViewById(R.id.update_upassword);
        updatebtn = findViewById(R.id.update_udata);


        email = getIntent().getExtras().getString("email");
        //Toast.makeText(this,email, Toast.LENGTH_LONG).show();
        uemail.setText(email);

        cancel=(Button)findViewById(R.id.cancel);
        cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(updateUser.this,UserData.class);
                startActivity(i);
            }
        });

        updatebtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boolean isupdated = myDb.updateUData(uemail.getText().toString(),uname.getText().toString(),ucontact.getText().toString(),ucity.getSelectedItem().toString(),upassword.getText().toString());
                if(isupdated){
                    Toast.makeText(updateUser.this,"Data Updated Successfully",Toast.LENGTH_LONG).show();
                }else{
                    Toast.makeText(updateUser.this,"Data not Updated...try again",Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}
