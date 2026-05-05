package com.example.p1_pedrohenriquemartins.banco;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "respostas")
public class Resposta {
    @PrimaryKey(autoGenerate = true)
    public int id;
    
    public int entrevistadoId;
    public String frequenciaCinema;
    public String filmeReexibicao;
    public String problemasCinema;
    public String cidade;
    public String pais;
    public String dataHora;

    public Resposta(int entrevistadoId, String frequenciaCinema, String filmeReexibicao, String problemasCinema, String cidade, String pais, String dataHora) {
        this.entrevistadoId = entrevistadoId;
        this.frequenciaCinema = frequenciaCinema;
        this.filmeReexibicao = filmeReexibicao;
        this.problemasCinema = problemasCinema;
        this.cidade = cidade;
        this.pais = pais;
        this.dataHora = dataHora;
    }
}
