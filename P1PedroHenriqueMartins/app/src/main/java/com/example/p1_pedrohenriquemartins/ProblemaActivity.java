package com.example.p1_pedrohenriquemartins;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ProblemaActivity extends AppCompatActivity {
    Button btEnv, btVoltar;
    LinearLayout layoutCheckboxes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_problema);

        btEnv = findViewById(R.id.btEnv);
        btVoltar = findViewById(R.id.btVoltar);
        layoutCheckboxes = findViewById(R.id.layoutCheckboxes);

        btEnv.setOnClickListener(v -> {
            List<String> selecionados = new ArrayList<>();
            for (int i = 0; i < layoutCheckboxes.getChildCount(); i++) {
                View view = layoutCheckboxes.getChildAt(i);
                if (view instanceof CheckBox) {
                    CheckBox cb = (CheckBox) view;
                    if (cb.isChecked()) {
                        selecionados.add(cb.getText().toString());
                    }
                }
            }

            if (selecionados.size() != 3) {
                Toast.makeText(this, "Selecione exatamente 3 problemas!", Toast.LENGTH_SHORT).show();
                return;
            }

            String prob = String.join(", ", selecionados);
            

            String dataHora = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault()).format(new Date());

            String filme = getIntent().getStringExtra("filmeReexibicao");
            String freq = getIntent().getStringExtra("frequenciaCinema");

            Intent intent = new Intent(ProblemaActivity.this, EntrevistadosActivity.class);
            intent.putExtra("filmeReexibicao", filme);
            intent.putExtra("frequenciaCinema", freq);
            intent.putExtra("problemasCinema", prob);
            intent.putExtra("dataHora", dataHora);
            startActivity(intent);
        });

        btVoltar.setOnClickListener(v -> finish());
    }
}
