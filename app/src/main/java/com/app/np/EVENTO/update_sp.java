package com.app.np.EVENTO;

import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

public class update_sp extends AppCompatActivity {

    DataBaseHelper myDb;
    EditText spemail,spname,spcontact,sppassword;
    Spinner spcity,sservice;
    Button updatebtn;
    Button cancel;
    String email;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_sp);

        myDb = new DataBaseHelper(this);
        spemail = findViewById(R.id.update_spemail);
        spemail.setEnabled(false);
        spname = findViewById(R.id.update_spname);
        spcontact = findViewById(R.id.update_spcontact);
        spcity = findViewById(R.id.update_spcity);
        sservice = findViewById(R.id.signup_servicesp);
        sppassword = findViewById(R.id.update_sppassword);
        updatebtn = findViewById(R.id.update_spdata);

        email = getIntent().getExtras().getString("spemail");
        //Toast.makeText(this,email, Toast.LENGTH_LONG).show();
        spemail.setText(email);

        cancel=(Button)findViewById(R.id.cancel_sp);
        cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(update_sp.this,manage_SP.class);
                startActivity(i);
            }
        });

        updatebtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String str = sservice.getSelectedItem().toString();
                boolean isupdated = myDb.updateSPData(spemail.getText().toString(),spname.getText().toString(),spcontact.getText().toString(),spcity.getSelectedItem().toString(),sppassword.getText().toString(),str);
                if(isupdated){
                    Toast.makeText(update_sp.this,"Data Updated Successfully",Toast.LENGTH_LONG).show();
                }else{
                    Toast.makeText(update_sp.this,"Data not Updated...try again",Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}
