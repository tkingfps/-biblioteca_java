package org.senai.exemplos.conexao;

import com.mysql.cj.x.protobuf.MysqlxDatatypes;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexao {
    private static final String conn = "jdbc:mysql://localhost:3306/db_biblioteca?User=root&password=root";

    public static Connection conectar (){
        try{
          Connection conexao = DriverManager.getConnection(conn);
            System.out.println("conexão com sucesso");
            return conexao;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao conectar com o banco de dados", e);
        }
    }
}
