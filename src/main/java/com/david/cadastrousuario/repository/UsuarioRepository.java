package com.david.cadastrousuario.repository;

import com.david.cadastrousuario.config.ConexaoMysql;
import com.david.cadastrousuario.exception.ErrosValidacaoCadastro;
import com.david.cadastrousuario.model.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioRepository {

    public static void salvar(Usuario usuario) {
        Connection conn = ConexaoMysql.getConexao();

        String sql = "INSERT INTO usuarios (nome, usuario, senha) VALUES (?, ?, ?)";

        try {
            PreparedStatement stmt = conn.prepareStatement(sql);


            stmt.setString(1,usuario.getNome());
            stmt.setString(2,usuario.getUsuario());
            stmt.setString(3,usuario.getSenha());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public static boolean autenticarSenha(String usuario, String senha) {
        Connection conn = ConexaoMysql.getConexao();

        String sql = "SELECT SENHA FROM USUARIOS WHERE USUARIO = ?";

        try{
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1,usuario);

            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                String senhaBanco = rs.getString("senha");
                if(senhaBanco.equals(senha)){
                    return true;
                }else{
                    return false;
                }
            }else{
                return false;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }catch (ErrosValidacaoCadastro e){
            throw new ErrosValidacaoCadastro(e.getMessage());
        }
    }

    public static String buscarNome(String usuario){

        Connection conn = ConexaoMysql.getConexao();
        String sql = "SELECT NOME FROM USUARIOS WHERE USUARIO = ?";

        try{
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1,usuario);

            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                String nome = rs.getString("NOME");
                return nome;
            }else{
                return null;
            }

        }catch (ErrosValidacaoCadastro e){
            throw new ErrosValidacaoCadastro(e.getMessage());
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
