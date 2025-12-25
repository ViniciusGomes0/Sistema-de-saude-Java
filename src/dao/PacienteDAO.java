package dao;

import database.Conexao;
import model.Paciente;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class PacienteDAO {

    public void salvar(Paciente paciente) {
        String sql = "INSERT INTO paciente (nome, cpf, idade) VALUES (?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, paciente.getNome());
            stmt.setString(2, paciente.getCpf());
            stmt.setInt(3, paciente.getIdade());
            stmt.executeUpdate();

            System.out.println("Paciente salvo no banco!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
