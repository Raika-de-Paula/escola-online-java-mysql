package com.escola.dao;

import com.escola.db.ConnectionFactory;
import com.escola.model.Professor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProfessorDAO {

    // ---------- INSERT (procedure: pessoa + professor em transacao) ----------
    public int cadastrar(String nome, String cpf, Date dataNascimento, String titulacao, String biografia) {
        String sql = "{CALL sp_cadastrar_professor(?, ?, ?, ?, ?, ?)}";
        try (Connection con = ConnectionFactory.getConnection();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setString(1, nome);
            cs.setString(2, cpf);
            cs.setDate(3, dataNascimento);
            cs.setString(4, titulacao);
            cs.setString(5, biografia);
            cs.registerOutParameter(6, Types.INTEGER);

            cs.execute();
            return cs.getInt(6);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao cadastrar professor", e);
        }
    }

    // ---------- SELECT (todos, via view) ----------
    public List<Professor> listarTodos() {
        String sql = "SELECT id_professor, nome, cpf, data_nascimento, titulacao, biografia FROM vw_professor";
        List<Professor> professores = new ArrayList<>();

        try (Connection con = ConnectionFactory.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                professores.add(mapear(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar professores", e);
        }
        return professores;
    }

    // ---------- UPDATE ----------
    public boolean atualizar(Professor professor) {
        String sqlPessoa = "UPDATE pessoa SET nome = ?, cpf = ?, data_nascimento = ? WHERE id_pessoa = ?";
        String sqlProf   = "UPDATE professor SET titulacao = ?, biografia = ? WHERE id_professor = ?";

        try (Connection con = ConnectionFactory.getConnection()) {
            con.setAutoCommit(false);
            try (PreparedStatement ps1 = con.prepareStatement(sqlPessoa);
                 PreparedStatement ps2 = con.prepareStatement(sqlProf)) {

                ps1.setString(1, professor.getNome());
                ps1.setString(2, professor.getCpf());
                ps1.setDate(3, Date.valueOf(professor.getDataNascimento()));
                ps1.setInt(4, professor.getIdProfessor());
                ps1.executeUpdate();

                ps2.setString(1, professor.getTitulacao());
                ps2.setString(2, professor.getBiografia());
                ps2.setInt(3, professor.getIdProfessor());
                ps2.executeUpdate();

                con.commit();
                return true;
            } catch (SQLException e) {
                con.rollback();
                throw e;
            } finally {
                con.setAutoCommit(true);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar professor", e);
        }
    }

    // ---------- DELETE ----------
    public boolean excluir(int idProfessor) {
        String sql = "DELETE FROM pessoa WHERE id_pessoa = ?";
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idProfessor);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao excluir professor: " + e.getMessage(), e);
        }
    }

    private Professor mapear(ResultSet rs) throws SQLException {
        return new Professor(
                rs.getInt("id_professor"),
                rs.getString("nome"),
                rs.getString("cpf"),
                rs.getDate("data_nascimento").toLocalDate(),
                rs.getString("titulacao"),
                rs.getString("biografia")
        );
    }
}
