package com.example.p1_pedrohenriquemartins;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class EspontaneaActivity extends AppCompatActivity {
    Button btEnv, btVoltar;
    EditText editTextFilme;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_espontanea);

        btEnv = findViewById(R.id.btEnv);
        btVoltar = findViewById(R.id.btVoltar);
        editTextFilme = findViewById(R.id.editTextText);

        btEnv.setOnClickListener(v -> {
            String filme = editTextFilme.getText().toString();
            Intent intent = new Intent(EspontaneaActivity.this, EstimuladaActivity.class);
            intent.putExtra("filmeReexibicao", filme);
            startActivity(intent);
        });

        btVoltar.setOnClickListener(v -> finish());
    }
}
