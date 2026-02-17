package com.app.np.EVENTO;

import android.content.Intent;
import android.database.Cursor;
import android.icu.text.UnicodeSetSpanner;
import android.provider.ContactsContract;
import android.support.v7.app.AlertDialog;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class manageUser extends AppCompatActivity {

    Button see,update,delete;
    DataBaseHelper myDb;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_user);

        myDb = new DataBaseHelper(this);

        see = findViewById(R.id.btn_viewuser);
        update =findViewById(R.id.btn_updateuser);
        delete = findViewById(R.id.btn_deleteuser);
        ViewAll();

        update.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i  = new Intent(manageUser.this,updateUser.class);
                startActivity(i);
            }
        });

        delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder mBuilder = new AlertDialog.Builder(manageUser.this);
                View mView = getLayoutInflater().inflate(R.layout.dialog_delete_design,null);
                final EditText mEmail = mView.findViewById(R.id.demail);
                Button del = mView.findViewById(R.id.del_Urecord);

                del.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if(!mEmail.getText().toString().isEmpty()){
                            //delete logic done here below

                            Integer deletedRows = myDb.deleteUData(mEmail.getText().toString());
                            if(deletedRows > 0){
                                Toast.makeText(manageUser.this,"Data Deleted Successfully",Toast.LENGTH_LONG).show();
                            }else {
                                Toast.makeText(manageUser.this,"Data not Deleted...Please try again",Toast.LENGTH_LONG).show();
                            }
                        }else{
                            Toast.makeText(manageUser.this,"Please enter the Email Id first",Toast.LENGTH_LONG).show();
                        }}
                });

                mBuilder.setView(mView);
                mBuilder.setCancelable(true);
                AlertDialog dialog = mBuilder.create();
                dialog.show();
            }
        });
    }

    public void ViewAll(){
        see.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Cursor res = myDb.getAllUData();
                if(res.getCount() == 0){
                    //show msg
                    showMessage("Error","No Data Found");
                    return;
                }
                StringBuffer buffer = new StringBuffer();
                while (res.moveToNext()){
                    buffer.append("Email : "+ res.getString(0)+"\n");
                    buffer.append("Name : "+ res.getString(1)+"\n");
                    buffer.append("Contact : "+ res.getString(2)+"\n");
                    buffer.append("City : "+ res.getString(3)+"\n");
                    buffer.append("Passeord : "+ res.getString(4)+"\n"+"\n");
                }
                //show all data
                showMessage("Data",buffer.toString());
            }
        });
    }

    public void showMessage(String title,String Message){
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setCancelable(true);
        builder.setTitle(title);
        builder.setMessage(Message);
        builder.show();
    }

}
