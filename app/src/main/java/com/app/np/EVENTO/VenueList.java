package com.app.np.EVENTO;

import android.content.Intent;
import android.graphics.Typeface;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

public class VenueList extends AppCompatActivity {

    private Button button;


    int[] IMAGES = {R.drawable.concert_2, R.drawable.concert_3, R.drawable.hall1, R.drawable.hall2,R.drawable.hall3, R.drawable.open_hall1, R.drawable.hall4,R.drawable.open_hall3,R.drawable.open_hall2,R.drawable.open_hall4};

    String[] DESCRIPTIONS = {"Hard Rock Cafe","Cafe Exotica","The Grand Hotel","City Point","Shivshanti Resort","Bluehole","Townhall","Madhuban Resort","Paradise Lake","Silverstar Hotel"};

    String[] PRICE = {"₹50000","₹25000","₹20000","₹42000","₹31000","₹19000","₹37000","₹21000","₹37000","₹20000"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_venue_list);

        //intent
        button=(Button)findViewById(R.id.BACK8);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(VenueList.this, sub_menu_drawer.class);
                startActivity(i);
            }
        });

        //font
        TextView textView = (TextView)findViewById(R.id.customTextView1);
        Typeface font = Typeface.createFromAsset(getAssets(),"fonts/Lobster_1.3.otf");
        textView.setTypeface(font);


        ListView listView = (ListView) findViewById(R.id.listView);
        CustomAdapter customAdapter = new CustomAdapter();
        listView.setAdapter(customAdapter);

        //navu
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Toast.makeText(VenueList.this,DESCRIPTIONS[position],Toast.LENGTH_SHORT).show();
            }
        });

    }
    class CustomAdapter extends BaseAdapter {


        @Override
        public int getCount() {
            return IMAGES.length;
        }

        @Override
        public Object getItem(int i) {
            return null;
        }

        @Override
        public long getItemId(int i) {
            return 0;
        }

        @Override
        public View getView(int i, View view, ViewGroup viewGroup) {
            view = getLayoutInflater().inflate(R.layout.customlayout_venuelist,null);

            ImageView imageView = (ImageView)view.findViewById(R.id.venueimage);
            TextView textView_description = (TextView) view.findViewById(R.id.venuename);
            TextView price =  view.findViewById(R.id.venueprice);

            imageView.setImageResource(IMAGES[i]);
            price.setText(PRICE[i]);
            textView_description.setText(DESCRIPTIONS[i]);


            return view;
        }
    }
}
