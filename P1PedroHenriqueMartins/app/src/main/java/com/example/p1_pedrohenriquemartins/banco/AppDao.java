package com.example.p1_pedrohenriquemartins.banco;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
public interface AppDao {
    @Insert
    long inserirEntrevistado(Entrevistado entrevistado);

    @Insert
    void inserirResposta(Resposta resposta);

    @Insert
    void inserirUsuario(Usuario usuario);

    @Query("SELECT * FROM usuarios WHERE email = :email AND senha = :senha LIMIT 1")
    Usuario login(String email, String senha);

    @Query("SELECT * FROM usuarios")
    List<Usuario> listarTodosUsuarios();

    @Query("SELECT * FROM entrevistados")
    List<Entrevistado> listarTodosEntrevistados();

    @Query("SELECT * FROM respostas")
    List<Resposta> listarTodasRespostas();

    @Query("DELETE FROM respostas")
    void apagarTodasRespostas();

    @Query("DELETE FROM entrevistados")
    void apagarTodosEntrevistados();
}
