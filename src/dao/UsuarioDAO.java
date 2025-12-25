package dao;

import database.Conexao;
import model.Usuario;
import util.HashUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UsuarioDAO {

    // CADASTRO
    public void cadastrar(Usuario usuario) {
        String sql = "INSERT INTO usuario (email, senha) VALUES (?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, usuario.getEmail());
            stmt.setString(2, HashUtil.hashSenha(usuario.getSenha()));
            stmt.executeUpdate();

            System.out.println("Usuário cadastrado com sucesso!");

        } catch (Exception e) {
            System.out.println("Erro ao cadastrar usuário.");
        }
    }

    // LOGIN
    public boolean login(String email, String senha) {
        String sql = "SELECT * FROM usuario WHERE email = ? AND senha = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            stmt.setString(2, HashUtil.hashSenha(senha));

            ResultSet rs = stmt.executeQuery();
            return rs.next(); // se encontrou usuário

        } catch (Exception e) {
            return false;
        }
    }
}
