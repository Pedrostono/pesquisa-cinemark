package com.example.p1_pedrohenriquemartins;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.example.p1_pedrohenriquemartins.banco.AppDatabase;
import com.example.p1_pedrohenriquemartins.banco.Entrevistado;
import com.example.p1_pedrohenriquemartins.banco.Resposta;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.components.LegendEntry;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RespostasActivity extends AppCompatActivity {
    BarChart barChart, barChart2;
    TextView tvFilmesLista;
    LinearLayout layoutListaRespostas;
    Button btVoltarAdm, btApagar;
    AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_respostas);

        barChart = findViewById(R.id.barChart);
        barChart2 = findViewById(R.id.barChart2);
        tvFilmesLista = findViewById(R.id.tvFilmesLista);
        layoutListaRespostas = findViewById(R.id.layoutListaRespostas);
        btVoltarAdm = findViewById(R.id.btVoltarAdm);
        btApagar = findViewById(R.id.btApagar);
        db = AppDatabase.getInstance(this);

        btVoltarAdm.setOnClickListener(v -> finish());
        
        btApagar.setOnClickListener(v -> confirmacaoApagarDados());

        carregarDados();
    }

    private void confirmacaoApagarDados() {
        new AlertDialog.Builder(this)
                .setTitle("Limpar Dados")
                .setMessage("Tem certeza que deseja apagar todas as pesquisas e entrevistados? Os usuários do sistema não serão afetados.")
                .setPositiveButton("Sim, Apagar", (dialog, which) -> {
                    db.appDao().apagarTodasRespostas();
                    db.appDao().apagarTodosEntrevistados();
                    
                    carregarDados();
                    Toast.makeText(this, "Todos os dados de pesquisas foram removidos!", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }

    private void carregarDados() {
        List<Resposta> respostas = db.appDao().listarTodasRespostas();
        List<Entrevistado> entrevistados = db.appDao().listarTodosEntrevistados();

        layoutListaRespostas.removeAllViews();

        if (respostas.isEmpty()) {
            tvFilmesLista.setText("Nenhuma resposta cadastrada.");
            barChart.clear();
            barChart2.clear();
            return;
        }

        configurarGraficoBarras(respostas);
        configurarGraficoBarras2(respostas);
        exibirListaFilmes(respostas);

        for (Resposta r : respostas) {
            String nomeEntrevistado = "Anônimo";
            String telefoneEntrevistado = "Não informado";
            for (Entrevistado e : entrevistados) {
                if (e.id == r.entrevistadoId) {
                    nomeEntrevistado = e.nome;
                    telefoneEntrevistado = e.telefone;
                    break;
                }
            }

            String localStr = (r.cidade != null && !r.cidade.isEmpty()) ? "\nLocal: " + r.cidade : "\nLocal: Não identificado";
            String dataHoraStr = (r.dataHora != null) ? "\nData/Hora: " + r.dataHora : "";

            TextView item = new TextView(this);
            item.setText("Entrevistado: " + nomeEntrevistado +
                    "\nTelefone: " + telefoneEntrevistado +
                    localStr +
                    dataHoraStr +
                    "\n------------------------------");
            item.setTextColor(Color.WHITE);
            item.setPadding(0, 10, 0, 10);
            layoutListaRespostas.addView(item);
        }
    }

    private void configurarGraficoBarras(List<Resposta> respostas) {
        Map<String, Integer> contagem = new HashMap<>();
        for (Resposta r : respostas) {
            if (r.problemasCinema != null) {
                String[] probs = r.problemasCinema.split(", ");
                for (String p : probs) {
                    contagem.put(p, contagem.getOrDefault(p, 0) + 1);
                }
            }
        }

        List<Map.Entry<String, Integer>> listaOrdenada = new ArrayList<>(contagem.entrySet());
        Collections.sort(listaOrdenada, (a, b) -> b.getValue().compareTo(a.getValue()));

        List<BarEntry> entries = new ArrayList<>();
        List<LegendEntry> legendEntries = new ArrayList<>();
        int limite = Math.min(listaOrdenada.size(), 10);
        int[] colors = new int[limite];
        int[] colorPalette = {
            Color.rgb(255, 102, 0), Color.rgb(245, 199, 0), Color.rgb(106, 150, 31),
            Color.rgb(179, 100, 53), Color.rgb(64, 89, 128), Color.rgb(149, 165, 124),
            Color.rgb(217, 184, 162), Color.rgb(191, 134, 134), Color.rgb(179, 48, 80),
            Color.rgb(193, 37, 82)
        };

        for (int i = 0; i < limite; i++) {
            Map.Entry<String, Integer> entry = listaOrdenada.get(i);
            entries.add(new BarEntry(i, entry.getValue()));
            
            int color = colorPalette[i % colorPalette.length];
            colors[i] = color;
            
            LegendEntry legendEntry = new LegendEntry();
            legendEntry.label = entry.getKey();
            legendEntry.formColor = color;
            legendEntry.form = Legend.LegendForm.SQUARE;
            legendEntries.add(legendEntry);
        }

        BarDataSet dataSet = new BarDataSet(entries, "");
        dataSet.setColors(colors);
        dataSet.setValueTextColor(Color.WHITE);
        dataSet.setValueTextSize(12f);

        BarData data = new BarData(dataSet);
        barChart.setData(data);

        XAxis xAxis = barChart.getXAxis();
        xAxis.setDrawLabels(false);
        xAxis.setDrawGridLines(false);
        xAxis.setTextColor(Color.WHITE);

        barChart.getAxisLeft().setTextColor(Color.WHITE);
        barChart.getAxisRight().setEnabled(false);
        
        Legend legend = barChart.getLegend();
        legend.setEnabled(true);
        legend.setTextColor(Color.WHITE);
        legend.setWordWrapEnabled(true);
        legend.setCustom(legendEntries);

        barChart.getDescription().setEnabled(false);
        barChart.animateY(1000);
        barChart.invalidate();
    }

    private void configurarGraficoBarras2(List<Resposta> respostas) {
        Map<String, Integer> contagem = new HashMap<>();
        for (Resposta r : respostas) {
            if (r.frequenciaCinema != null) {
                String[] freq = r.frequenciaCinema.split(", ");
                for (String p : freq) {
                    contagem.put(p, contagem.getOrDefault(p, 0) + 1);
                }
            }
        }

        List<Map.Entry<String, Integer>> listaOrdenada = new ArrayList<>(contagem.entrySet());
        Collections.sort(listaOrdenada, (a, b) -> b.getValue().compareTo(a.getValue()));

        List<BarEntry> entries = new ArrayList<>();
        List<LegendEntry> legendEntries = new ArrayList<>();
        int limite = Math.min(listaOrdenada.size(), 10);
        int[] colors = new int[limite];
        int[] colorPalette = {
                Color.rgb(255, 102, 0), Color.rgb(245, 199, 0), Color.rgb(106, 150, 31),
                Color.rgb(179, 100, 53), Color.rgb(64, 89, 128), Color.rgb(149, 165, 124),
                Color.rgb(217, 184, 162), Color.rgb(191, 134, 134), Color.rgb(179, 48, 80),
                Color.rgb(193, 37, 82)
        };

        for (int i = 0; i < limite; i++) {
            Map.Entry<String, Integer> entry = listaOrdenada.get(i);
            entries.add(new BarEntry(i, entry.getValue()));

            int color = colorPalette[i % colorPalette.length];
            colors[i] = color;

            LegendEntry legendEntry = new LegendEntry();
            legendEntry.label = entry.getKey();
            legendEntry.formColor = color;
            legendEntry.form = Legend.LegendForm.SQUARE;
            legendEntries.add(legendEntry);
        }

        BarDataSet dataSet = new BarDataSet(entries, "");
        dataSet.setColors(colors);
        dataSet.setValueTextColor(Color.WHITE);
        dataSet.setValueTextSize(12f);

        BarData data = new BarData(dataSet);
        barChart2.setData(data);

        XAxis xAxis = barChart2.getXAxis();
        xAxis.setDrawLabels(false);
        xAxis.setDrawGridLines(false);
        xAxis.setTextColor(Color.WHITE);

        barChart2.getAxisLeft().setTextColor(Color.WHITE);
        barChart2.getAxisRight().setEnabled(false);

        Legend legend = barChart2.getLegend();
        legend.setEnabled(true);
        legend.setTextColor(Color.WHITE);
        legend.setWordWrapEnabled(true);
        legend.setCustom(legendEntries);

        barChart2.getDescription().setEnabled(false);
        barChart2.animateY(1000);
        barChart2.invalidate();
    }

    private void exibirListaFilmes(List<Resposta> respostas) {
        Map<String, Integer> contagemFilmes = new HashMap<>();
        for (Resposta r : respostas) {
            if (r.filmeReexibicao != null && !r.filmeReexibicao.trim().isEmpty()) {
                String filmeNormalizado = r.filmeReexibicao.trim().toLowerCase();
                contagemFilmes.put(filmeNormalizado, contagemFilmes.getOrDefault(filmeNormalizado, 0) + 1);
            }
        }
        List<Map.Entry<String, Integer>> listaOrdenada = new ArrayList<>(contagemFilmes.entrySet());
        Collections.sort(listaOrdenada, (a, b) -> b.getValue().compareTo(a.getValue()));

        StringBuilder filmesTexto = new StringBuilder();
        for (Map.Entry<String, Integer> entry : listaOrdenada) {
            String nomeExibicao = entry.getKey().substring(0, 1).toUpperCase() + entry.getKey().substring(1);
            filmesTexto.append("• ").append(nomeExibicao).append(" (").append(entry.getValue()).append(")\n");
        }
        tvFilmesLista.setText(filmesTexto.toString());
    }
}
