package com.example.p1_pedrohenriquemartins.banco;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "entrevistados")
public class Entrevistado {
    @PrimaryKey(autoGenerate = true)
    public int id;
    
    public String nome;
    public String cpf;
    public String telefone;

    public Entrevistado(String nome, String cpf, String telefone) {
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
    }
}
