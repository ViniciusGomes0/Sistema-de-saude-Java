package dao;

import database.Conexao;
import model.Medico;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class MedicoDAO {

    public void salvar(Medico medico) {
        String sql = "INSERT INTO medico (nome, especialidade) VALUES (?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, medico.getNome());
            stmt.setString(2, medico.getEspecialidade());
            stmt.executeUpdate();

            System.out.println("Médico salvo no banco!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
