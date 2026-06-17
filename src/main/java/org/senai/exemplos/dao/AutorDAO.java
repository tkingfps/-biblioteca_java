package org.senai.exemplos.dao;

import org.senai.exemplos.conexao.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AutorDAO {
    public void salvarCategoria(String nomeAutor) {
        String sql = "INSERT INTO nome (nome) VALUES (?)";

        try {
            Connection conexao = Conexao.conectar();
            PreparedStatement stmt = conexao.prepareStatement(sql);
            stmt.setString(1, nomeAutor);

            stmt.executeUpdate();
            stmt.close();
            conexao.close();
        } catch (SQLException erro) {
            erro.printStackTrace();
        }
    }
}