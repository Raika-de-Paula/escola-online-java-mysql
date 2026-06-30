package com.escola.dao;

import com.escola.db.ConnectionFactory;
import com.escola.model.Matricula;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MatriculaDAO {

    // ---------- INSERT ----------
    public int matricular(int idAluno, int idCurso) {
        String sql = "{CALL sp_matricular_aluno(?, ?, ?)}";
        try (Connection con = ConnectionFactory.getConnection();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, idAluno);
            cs.setInt(2, idCurso);
            cs.registerOutParameter(3, Types.INTEGER);

            cs.execute();
            return cs.getInt(3);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao matricular aluno: " + e.getMessage(), e);
        }
    }

    // ---------- SELECT ----------
    public List<Matricula> listarTodas() {
        String sql = "SELECT id_matricula, status, data_matricula, id_aluno, id_curso FROM matricula";
        List<Matricula> matriculas = new ArrayList<>();

        try (Connection con = ConnectionFactory.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                matriculas.add(mapear(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar matriculas", e);
        }
        return matriculas;
    }

    public void listarDetalhado() {
        String sql = "SELECT id_matricula, status, data_matricula, nome_aluno, nome_curso FROM vw_matricula_detalhada";
        try (Connection con = ConnectionFactory.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.printf("Matricula[%d] %s - %s - status=%s - data=%s%n",
                        rs.getInt("id_matricula"), rs.getString("nome_aluno"),
                        rs.getString("nome_curso"), rs.getString("status"),
                        rs.getDate("data_matricula"));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar matriculas detalhadas", e);
        }
    }

    // ---------- UPDATE ----------
    public boolean cancelar(int idMatricula) {
        String sql = "{CALL sp_cancelar_matricula(?)}";
        try (Connection con = ConnectionFactory.getConnection();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, idMatricula);
            cs.execute();
            return true;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao cancelar matricula", e);
        }
    }

    // ---------- UPDATE ----------
    public boolean atualizarStatus(int idMatricula, String novoStatus) {
        String sql = "UPDATE matricula SET status = ? WHERE id_matricula = ?";
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, novoStatus);
            ps.setInt(2, idMatricula);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar status da matricula", e);
        }
    }

    // ---------- DELETE ----------
    public boolean excluir(int idMatricula) {
        String sql = "DELETE FROM matricula WHERE id_matricula = ?";
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idMatricula);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao excluir matricula", e);
        }
    }

    public void matricularEmDoisCursos(int idAluno, int idCurso1, int idCurso2) {
        String sqlInsert = "INSERT INTO matricula (id_aluno, id_curso, status, data_matricula) VALUES (?, ?, 'ATIVA', CURDATE())";

        try (Connection con = ConnectionFactory.getConnection()) {
            con.setAutoCommit(false);

            try (PreparedStatement ps = con.prepareStatement(sqlInsert)) {
                ps.setInt(1, idAluno);
                ps.setInt(2, idCurso1);
                ps.executeUpdate();

                ps.setInt(1, idAluno);
                ps.setInt(2, idCurso2);
                ps.executeUpdate();

                con.commit();
                System.out.println("Aluno matriculado em ambos os cursos com sucesso.");
            } catch (SQLException e) {
                con.rollback();
                System.out.println("Falha na matricula dupla, transacao revertida: " + e.getMessage());
            } finally {
                con.setAutoCommit(true);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro de conexao na transacao", e);
        }
    }

    private Matricula mapear(ResultSet rs) throws SQLException {
        return new Matricula(
                rs.getInt("id_matricula"),
                rs.getString("status"),
                rs.getDate("data_matricula").toLocalDate(),
                rs.getInt("id_aluno"),
                rs.getInt("id_curso")
        );
    }
}
