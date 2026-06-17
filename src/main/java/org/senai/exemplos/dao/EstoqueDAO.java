package org.senai.exemplos.dao;

import org.senai.exemplos.conexao.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class EstoqueDAO {


        public void salvarEstoque(int quantEstoque, int quantIdeal, int idLivro) {

            String sql = "INSERT INTO estoque (quant_estoque, quant_ideal, id_livro) VALUES (?, ?, ?)";

            try {
                Connection conexao = Conexao.conectar();

                PreparedStatement stmt = conexao.prepareStatement(sql);

                stmt.setInt(1, quantEstoque);
                stmt.setInt(2, quantIdeal);
                stmt.setInt(3, idLivro);

                stmt.executeUpdate();

                stmt.close();
                conexao.close();

                System.out.println("Estoque salvo com sucesso!");

            } catch (SQLException erro) {
                System.out.println("Erro ao salvar estoque.");
                erro.printStackTrace();
            }
        }
    }

