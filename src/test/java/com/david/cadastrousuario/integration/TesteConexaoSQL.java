package com.david.cadastrousuario.integration;

import com.david.cadastrousuario.config.ConexaoMysql;

import java.sql.Connection;

public class TesteConexaoSQL {
    public static void main(String[] args) {
        Connection conn = ConexaoMysql.getConexao();

        if (conn != null) {
            System.out.println("Conectado com sucesso!");
        }else{
            System.out.println("Erro ao conectar com o banco!");
        }
    }
}
