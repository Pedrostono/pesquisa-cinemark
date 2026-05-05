package com.example.p1_pedrohenriquemartins;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MenuEntActivity extends AppCompatActivity {
    Button btFin, btEst, btEsp;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_menu_ent);


        btEsp = findViewById(R.id.btEsp);
        btFin = findViewById(R.id.btFin);

        btEsp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irA;
                irA = new Intent(MenuEntActivity.this, EspontaneaActivity.class);
                startActivity(irA);
            }
        });



        btFin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irC;
                irC = new Intent(MenuEntActivity.this, LoginActivity.class);
                startActivity(irC);
            }
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}