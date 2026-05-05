package com.example.p1_pedrohenriquemartins;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import androidx.appcompat.app.AppCompatActivity;

public class EstimuladaActivity extends AppCompatActivity {
    Button btEnv, btVoltar;
    RadioGroup radioGroup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_estimulada);

        btEnv = findViewById(R.id.btEnv);
        btVoltar = findViewById(R.id.btVoltar);
        radioGroup = findViewById(R.id.radioGroupGeneros);

        btEnv.setOnClickListener(v -> {
            String filme = getIntent().getStringExtra("filmeReexibicao");
            
            int selectedId = radioGroup.getCheckedRadioButtonId();
            RadioButton rb = findViewById(selectedId);
            String freq = (rb != null) ? rb.getText().toString() : "Não informado";

            Intent intent = new Intent(EstimuladaActivity.this, ProblemaActivity.class);
            intent.putExtra("filmeReexibicao", filme);
            intent.putExtra("frequenciaCinema", freq);
            startActivity(intent);
        });

        btVoltar.setOnClickListener(v -> finish());
    }
}
