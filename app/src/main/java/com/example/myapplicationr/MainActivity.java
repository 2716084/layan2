package com.example.myapplicationr;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.FrameLayout;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarMenu;
import com.google.android.material.navigation.NavigationBarView;

public class MainActivity extends AppCompatActivity {
homeFragment home;
homeFragment2 exit;
homeFragment3 dash;
private BottomNavigationView nav,nav2,nav3;
public static FrameLayout homeFrame;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
         exit=new homeFragment2();
        setContentView(R.layout.activity_main);
        nav=findViewById(R.id.nav1);

        nav.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id=item.getItemId();
                if(id==R.id.mnuHome)
                    getSupportFragmentManager().beginTransaction().replace(R.id.frame1 ,home).commit();

                if(id==R.id.exit){
                    getSupportFragmentManager().beginTransaction().replace(R.id.frame1, exit).commit();
                }
                   return false;
            }

        });
home=new homeFragment();
homeFrame=findViewById(R.id.frame1);
getSupportFragmentManager().beginTransaction().replace(R.id.frame1 ,home).commit();

    }
}