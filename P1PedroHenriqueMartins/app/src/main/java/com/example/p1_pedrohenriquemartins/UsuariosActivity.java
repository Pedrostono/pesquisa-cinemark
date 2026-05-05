package com.example.p1_pedrohenriquemartins;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.p1_pedrohenriquemartins.banco.AppDatabase;
import com.example.p1_pedrohenriquemartins.banco.Usuario;
import java.util.ArrayList;
import java.util.List;

public class UsuariosActivity extends AppCompatActivity {
    ListView listView;
    Button btVoltar;
    AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_usuarios);

        listView = findViewById(R.id.listViewGeral);
        btVoltar = findViewById(R.id.btVoltar);
        db = AppDatabase.getInstance(this);

        btVoltar.setOnClickListener(v -> finish());

        exibirUsuarios();
    }

    private void exibirUsuarios() {
        List<Usuario> usuarios = db.appDao().listarTodosUsuarios();
        List<String> exibicao = new ArrayList<>();

        for (Usuario u : usuarios) {
            String cargo = u.ehAdm ? "ADM" : "Entrevistador";
            exibicao.add("Nome: " + u.nome + "\nEmail: " + u.email + "\nCargo: " + cargo);
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, exibicao);
        listView.setAdapter(adapter);
    }
}
