package org.senai.exemplos.dao;
import org.senai.exemplos.conexao.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CategoriaDAO {
    public  void salvarCategoria (String classificacao){
        String sql  = "INSERT INTO categoria (classificacao, data) VALUES (?, ?)";

        try {
            Connection conexao = Conexao.conectar();
            PreparedStatement stmt = conexao.prepareStatement(sql);
            stmt.setString(1, classificacao);

            stmt.executeUpdate();
            stmt.close();
            conexao.close();
        }catch (SQLException erro){
            erro.printStackTrace();
        }
    }

}
