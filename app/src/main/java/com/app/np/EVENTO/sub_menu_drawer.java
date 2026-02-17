package com.app.np.EVENTO;

import android.content.Intent;
import android.os.Bundle;
import android.support.design.widget.NavigationView;
import android.support.v4.view.GravityCompat;
import android.support.v4.widget.DrawerLayout;
import android.support.v7.app.ActionBarDrawerToggle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

public class sub_menu_drawer extends AppCompatActivity
        implements NavigationView.OnNavigationItemSelectedListener {

    String email;
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

         email = getIntent().getExtras().getString("B");

        setContentView(R.layout.activity_sub_menu_drawer);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawer, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();

        NavigationView navigationView = (NavigationView) findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);
    }

    @Override
    public void onBackPressed() {
        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        if (drawer.isDrawerOpen(GravityCompat.START)) {
            drawer.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.sub_menu_drawer, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();

        return super.onOptionsItemSelected(item);
    }

    @SuppressWarnings("StatementWithEmptyBody")
    @Override
    public boolean onNavigationItemSelected(MenuItem item) {
        // Handle navigation view item clicks here.
        int id = item.getItemId();

        if (id == R.id.nav_Events) {
            Intent h = new Intent(sub_menu_drawer.this, EventList.class);
            startActivity(h);
        } else if (id == R.id.nav_Venue) {
            Intent h = new Intent(sub_menu_drawer.this, VenueList.class);
            startActivity(h);
        } else if (id == R.id.nav_FoodItems) {
            Intent h = new Intent(sub_menu_drawer.this,FoodItems_list.class);
            startActivity(h);
        } else if (id == R.id.nav_Equipments) {
            Intent h = new Intent(sub_menu_drawer.this,equipment_list.class);
            startActivity(h);
        } else if (id == R.id.nav_BookEvent) {
            Intent h = new Intent(sub_menu_drawer.this,bookEvent.class);
            h.putExtra("C",email);
            startActivity(h);
        } else if (id == R.id.nav_CancelEvent) {
            Intent h = new Intent(sub_menu_drawer.this,cancel_event.class);
            h.putExtra("D",email);
            startActivity(h);
        } else if (id == R.id.nav_exit) {
            Intent h = new Intent(sub_menu_drawer.this, activity_homepage_user.class);
            startActivity(h);
        }

        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        drawer.closeDrawer(GravityCompat.START);
        return true;
    }
}
