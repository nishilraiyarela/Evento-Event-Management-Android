package com.app.np.EVENTO;

import android.content.Intent;
import android.graphics.Typeface;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import java.util.ArrayList;

public class Gallery_user extends AppCompatActivity {

    private Button button;

    private final String image_titles[]= {
            "Seminar",
            "Conference",
            "Meeting",
            "Festival",
            "Birthday",
            "Birthday",
            "Concert",
            "Decor",
            "Festival",
            "Seminar",
            "Concert",
            "Meeting",
            "Wedding",
            "Festival",
            "Birthday",
            "Festival",
            "Seminar",
            "Wedding",
            "Birthday",
            "Concert",
            "Seminar",
            "Wedding",
            "Birthday",
            "Festival",
            "Concert",
            "Decor",
            "Seminar",
            "Wedding",
            "Birthday",
            "Festival",
            "Concert",
            "Wedding",
            "Seminar",
            "Festival",
            "Birthday",
            "Concert",
            "Decor",
            "Seminar",
            "Concert"
    };

    private final Integer image_ids[]= {
            R.drawable.seminar,
            R.drawable.conference,
            R.drawable.meetings,
            R.drawable.festival,
            R.drawable.birthday,
            R.drawable.bday0,
            R.drawable.concert2,
            R.drawable.decor3,
            R.drawable.festival,
            R.drawable.seminar0,
            R.drawable.concert0,
            R.drawable.meeting1,
            R.drawable.wedding0,
            R.drawable.festival2,
            R.drawable.bday1,
            R.drawable.festiva3,
            R.drawable.seminar1,
            R.drawable.wedding1,
            R.drawable.bday2__,
            R.drawable.concert1,
            R.drawable.seminar1__,
            R.drawable.wedding2,
            R.drawable.bday3__,
            R.drawable.festiva4,
            R.drawable.concert3,
            R.drawable.decor4,
            R.drawable.seminar2__,
            R.drawable.weddign_decor,
            R.drawable.bday__,
            R.drawable.festival5,
            R.drawable.concert4,
            R.drawable.weddign_decor2,
            R.drawable.seminar,
            R.drawable.festival7,
            R.drawable.bday3,
            R.drawable.concert5,
            R.drawable.decor0,
            R.drawable.seminar2,
            R.drawable.concert6
};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gallery_user);

        button=(Button)findViewById(R.id.BACK9);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Gallery_user.this, activity_homepage_user.class);
                startActivity(i);
            }
        });

        TextView textView = (TextView)findViewById(R.id.customTextView1);
        Typeface font = Typeface.createFromAsset(getAssets(),"fonts/Lobster_1.3.otf");
        textView.setTypeface(font);

        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.galllery);
        recyclerView.setHasFixedSize(true);

        RecyclerView.LayoutManager layoutManager = new GridLayoutManager(getApplicationContext(), 3);
        recyclerView.setLayoutManager(layoutManager);

        ArrayList<Cell> cells = prepareData();
        MyAdapter adapter = new MyAdapter(getApplicationContext(), cells);
        recyclerView.setAdapter(adapter);
    }

    private  ArrayList<Cell> prepareData(){
        ArrayList<Cell> theimage = new ArrayList<>();
        for(int i=0 ; i<image_titles.length ; i++){
            Cell cell = new Cell();
            cell.setTitle(image_titles[i]);
            cell.setImg(image_ids[i]);
            theimage.add(cell);
        }
        return theimage;
    }
}





















