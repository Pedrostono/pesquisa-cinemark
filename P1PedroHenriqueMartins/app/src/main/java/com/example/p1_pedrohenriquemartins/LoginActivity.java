package com.example.p1_pedrohenriquemartins;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.p1_pedrohenriquemartins.banco.AppDatabase;
import com.example.p1_pedrohenriquemartins.banco.Usuario;

import java.util.List;

public class LoginActivity extends AppCompatActivity {

    Button btSair, btEntrar;
    EditText editTextEmail, editTextSenha;
    AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        db = AppDatabase.getInstance(this);
        

        inicializarUsuarios();

        btEntrar = findViewById(R.id.btEntrar);
        btSair = findViewById(R.id.btSair);
        editTextEmail = findViewById(R.id.editTextTextEmailAddress);
        editTextSenha = findViewById(R.id.editTextNumberPassword);

        btEntrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = editTextEmail.getText().toString();
                String senha = editTextSenha.getText().toString();

                if (email.isEmpty() || senha.isEmpty()) {
                    Toast.makeText(LoginActivity.this, "Preencha todos os campos", Toast.LENGTH_SHORT).show();
                    return;
                }


                Usuario usuario = db.appDao().login(email, senha);

                if (usuario != null) {
                    Intent intent;
                    if (usuario.ehAdm) {

                        intent = new Intent(LoginActivity.this, MenuAdmActivity.class);
                    } else {

                        intent = new Intent(LoginActivity.this, MenuEntActivity.class);
                    }
                    startActivity(intent);
                } else {
                    Toast.makeText(LoginActivity.this, "Email ou senha incorretos", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btSair.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finishAffinity();
                System.exit(0);
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void inicializarUsuarios() {
        List<Usuario> lista = db.appDao().listarTodosUsuarios();
        if (lista.isEmpty()) {

            db.appDao().inserirUsuario(new Usuario("Administrador 1", "adm@cinemark.com", "123", true));
            db.appDao().inserirUsuario(new Usuario("Administrador 2", "admin", "admin", true));

            db.appDao().inserirUsuario(new Usuario("Entrevistador 1", "ent@cinemark.com", "456", false));
            db.appDao().inserirUsuario(new Usuario("Entrevistador 2", "entrevistador", "entrevistador", false));
            
            Toast.makeText(this, "Usuários iniciais criados", Toast.LENGTH_SHORT).show();
        }
    }
}
