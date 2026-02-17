package com.app.np.EVENTO;


import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.widget.SimpleCursorAdapter;
import android.widget.Toast;

public class DataBaseHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "user.db";

    //USER TABLE

    public static final String USER_INFO_TABLE = "user_table";
    public static final String SP_INFO_TABLE = "sp_table";
    public static final String EVENT_INFO_TABLE = "event_table";
    public static final String COL_1 = "email";
    public static final String COL_2 = "name";
    public static final String COL_3 = "contact";
    public static final String COL_4 = "city";
    public static final String COL_5 = "password";
    public static final String COL_6 = "service";


    public DataBaseHelper(Context context) {
        super(context, DATABASE_NAME, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
//, FOREIGN KEY(contact)REFERENCES user_table(contact)
        db.execSQL("create table " + USER_INFO_TABLE + " (email TEXT PRIMARY KEY  , name TEXT , contact TEXT (10) , city TEXT , password TEXT)");
        db.execSQL("create table " + SP_INFO_TABLE + " (email TEXT PRIMARY KEY , name TEXT , contact TEXT (10) , city TEXT , password TEXT,service TEXT)");
        db.execSQL("create table " + EVENT_INFO_TABLE + "(event_type TEXT , venue TEXT , date TEXT , payment_status TEXT , amount TEXT , email TEXT PRIMARY KEY  , name TEXT ,  contact TEXT,token TEXT )");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int arg1, int arg2) {
        db.execSQL("DROP TABLE IF EXISTS " + USER_INFO_TABLE);
        db.execSQL("DROP TABLE IF EXISTS " + SP_INFO_TABLE);
        db.execSQL("DROP TABLE IF EXISTS " + EVENT_INFO_TABLE);
        onCreate(db);
    }

    public boolean insertUData(String email, String name, String contact, String city, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_1, email);
        contentValues.put(COL_2, name);
        contentValues.put(COL_3, contact);
        contentValues.put(COL_4, city);
        contentValues.put(COL_5, password);

        long result = db.insert(USER_INFO_TABLE, null, contentValues);
        if (result == -1) {
            return false;
        } else
            return true;
    }

    public boolean insertSPData(String email, String name, String contact, String city, String password, String service) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_1, email);
        contentValues.put(COL_2, name);
        contentValues.put(COL_3, contact);
        contentValues.put(COL_4, city);
        contentValues.put(COL_5, password);
        contentValues.put(COL_6, service);

        long result = db.insert(SP_INFO_TABLE, null, contentValues);
        if (result == -1) {
            return false;
        } else
            return true;
    }

//    public boolean insertEventData(String email, String name, String contact, String city, String password) {
//        SQLiteDatabase db = this.getWritableDatabase();
//        ContentValues contentValues = new ContentValues();
//        contentValues.put(COL_1, email);
//        contentValues.put(COL_2, name);
//        contentValues.put(COL_3, contact);
//        contentValues.put(COL_4, city);
//        contentValues.put(COL_5, password);
//
//        long result = db.insert(USER_INFO_TABLE, null, contentValues);
//        if (result == -1) {
//            return false;
//        } else
//            return true;
//    }

    public Boolean chkEmailPass(String emailu, String passw) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor ep = db.rawQuery("SELECT * FROM user_table where email=? and password=?", new String[]{emailu, passw});
        ep.moveToFirst();

        if (ep.getCount() > 0) {

        if (ep.getString(4).equals(passw) && ep.getString(0).equals(emailu)) {
            return true;
        } else {
            return false;
        }
    }else {
            return false;
        }
    }


    public Cursor getAllUData(){
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor res = db.rawQuery("SELECT * FROM "+ USER_INFO_TABLE,null);
        return res;
    }

    public Cursor getAllSPData(){
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor res = db.rawQuery("SELECT * FROM "+ SP_INFO_TABLE,null);
        return res;
    }

    public Cursor getAllEventData(){
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor res = db.rawQuery("SELECT * FROM "+ EVENT_INFO_TABLE,null);
        return res;
    }

    public boolean updateUData(String email,String name,String contact,String city,String password){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_1,email);
        contentValues.put(COL_2,name);
        contentValues.put(COL_3,contact);
        contentValues.put(COL_4,city);
        contentValues.put(COL_5,password);
        db.update(USER_INFO_TABLE,contentValues,"email = ?",new String[]{ email });
        return true;
    }

    public boolean updateSPData(String email,String name,String contact,String city,String password,String service){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_1,email);
        contentValues.put(COL_2,name);
        contentValues.put(COL_3,contact);
        contentValues.put(COL_4,city);
        contentValues.put(COL_5,password);
        contentValues.put(COL_6,service);
        db.update(SP_INFO_TABLE,contentValues,"email = ?",new String[]{ email });
        return true;
    }

    public Integer deleteUData(String email){
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(USER_INFO_TABLE,"email = ?",new String[]{email});
    }

    public Integer deleteSPData(String email){
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(SP_INFO_TABLE,"email = ?",new String[]{email});
    }

    public  Boolean checkemailpassuser(String email,String password){
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery( "select * FROM user_table  where email=? and password=?",new String[]{email,password});
        if(cursor.getCount()>0)
        {
            return true;
        } else{
            return false;
        }
    }
}
