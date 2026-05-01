package com.kotlin.allmenus;

import android.os.Bundle;
import android.view.*;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView txtContext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtContext = findViewById(R.id.txtContext);

        // Register Context Menu
        registerForContextMenu(txtContext);
    }

    // =========================
    // 1. OPTIONS MENU + SUBMENU
    // =========================
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        // Normal menu items
        menu.add(0, 1, 0, "Home");
        menu.add(0, 2, 0, "About");

        // SubMenu
        SubMenu subMenu = menu.addSubMenu("Settings");
        subMenu.add(0, 3, 0, "Profile");
        subMenu.add(0, 4, 0, "Privacy");

        return true;
    }

    // =========================
    // OPTIONS MENU (FROM XML)
    // =========================
    /*@Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.menu_home) {
            Toast.makeText(this, "Home Clicked", Toast.LENGTH_SHORT).show();
        }
        else if (id == R.id.menu_about) {
            Toast.makeText(this, "About Clicked", Toast.LENGTH_SHORT).show();
        }
        else if (id == R.id.menu_profile) {
            Toast.makeText(this, "Profile Clicked", Toast.LENGTH_SHORT).show();
        }
        else if (id == R.id.menu_privacy) {
            Toast.makeText(this, "Privacy Clicked", Toast.LENGTH_SHORT).show();
        }

        return true;
    }
    */

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        switch (item.getItemId()) {

            case 1:
                Toast.makeText(this, "Home Clicked", Toast.LENGTH_SHORT).show();
                break;

            case 2:
                Toast.makeText(this, "About Clicked", Toast.LENGTH_SHORT).show();
                break;

            case 3:
                Toast.makeText(this, "Profile Clicked", Toast.LENGTH_SHORT).show();
                break;

            case 4:
                Toast.makeText(this, "Privacy Clicked", Toast.LENGTH_SHORT).show();
                break;
        }

        return true;
    }

    // =========================
    // 2. CONTEXT MENU
    // =========================
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v,
                                    ContextMenu.ContextMenuInfo menuInfo) {

        super.onCreateContextMenu(menu, v, menuInfo);

        menu.setHeaderTitle("Context Menu");

        menu.add(0, 5, 0, "Edit");
        menu.add(0, 6, 0, "Delete");
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {

        switch (item.getItemId()) {

            case 5:
                Toast.makeText(this, "Edit Selected", Toast.LENGTH_SHORT).show();
                break;

            case 6:
                Toast.makeText(this, "Delete Selected", Toast.LENGTH_SHORT).show();
                break;
        }

        return true;
    }
}