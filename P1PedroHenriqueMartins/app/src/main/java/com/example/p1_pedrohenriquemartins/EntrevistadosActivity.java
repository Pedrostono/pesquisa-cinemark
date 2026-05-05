package com.example.p1_pedrohenriquemartins;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.example.p1_pedrohenriquemartins.banco.AppDatabase;
import com.example.p1_pedrohenriquemartins.banco.Entrevistado;
import com.example.p1_pedrohenriquemartins.banco.Resposta;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.Priority;
import com.google.android.gms.tasks.CancellationTokenSource;

import java.io.IOException;
import java.util.List;
import java.util.Locale;

public class EntrevistadosActivity extends AppCompatActivity {

    EditText etNome, etTelefone;
    Button btFinalizar;
    FusedLocationProviderClient fusedLocationClient;
    String cidade = "";
    String pais = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_entrevistados);

        etNome = findViewById(R.id.etNome);
        etTelefone = findViewById(R.id.etTelefone);
        btFinalizar = findViewById(R.id.btFinalizar);

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);
        solicitarLocalizacaoAtual();

        btFinalizar.setOnClickListener(v -> {
            String nome = etNome.getText().toString().trim();
            String tel = etTelefone.getText().toString().trim();


            if (nome.isEmpty()) nome = "Anônimo";
            
            if (tel.isEmpty()) {
                Toast.makeText(this, "Por favor, informe o telefone", Toast.LENGTH_SHORT).show();
                return;
            }

            String filme = getIntent().getStringExtra("filmeReexibicao");
            String freq = getIntent().getStringExtra("frequenciaCinema");
            String prob = getIntent().getStringExtra("problemasCinema");
            String dataHora = getIntent().getStringExtra("dataHora");

            AppDatabase db = AppDatabase.getInstance(this);

            // removi a solicitação de cpf daqui

            Entrevistado novoEntrevistado = new Entrevistado(nome, "Não informado", tel);
            long idEntrevistado = db.appDao().inserirEntrevistado(novoEntrevistado);

            Resposta novaResposta = new Resposta((int) idEntrevistado, freq, filme, prob, cidade, pais, dataHora);
            db.appDao().inserirResposta(novaResposta);

            Toast.makeText(this, "Pesquisa Finalizada com Sucesso!", Toast.LENGTH_LONG).show();

            Intent intent = new Intent(this, MenuEntActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }

    private void solicitarLocalizacaoAtual() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 100);
            return;
        }

        CancellationTokenSource cts = new CancellationTokenSource();
        fusedLocationClient.getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, cts.getToken())
                .addOnSuccessListener(this, location -> {
                    if (location != null) {
                        converterCoordenadasEmEndereco(location);
                    }
                });
    }

    private void converterCoordenadasEmEndereco(Location location) {
        Geocoder geocoder = new Geocoder(this, Locale.getDefault());
        try {
            List<Address> addresses = geocoder.getFromLocation(location.getLatitude(), location.getLongitude(), 1);
            if (addresses != null && !addresses.isEmpty()) {
                Address adr = addresses.get(0);
                cidade = adr.getLocality();
                if (cidade == null) cidade = adr.getSubAdminArea();
                pais = adr.getCountryName();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 100 && grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            solicitarLocalizacaoAtual();
        }
    }
}
