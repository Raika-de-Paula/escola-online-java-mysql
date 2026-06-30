package com.escola.dao;

import com.escola.db.ConnectionFactory;
import com.escola.model.Curso;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CursoDAO {

    // ---------- INSERT ----------
    public int inserir(Curso curso) {
        String sql = "INSERT INTO curso (nome, descricao, carga_horaria, id_professor) VALUES (?, ?, ?, ?)";
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, curso.getNome());
            ps.setString(2, curso.getDescricao());
            ps.setInt(3, curso.getCargaHoraria());
            ps.setInt(4, curso.getIdProfessor());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir curso", e);
        }
        return -1;
    }

    // ---------- SELECT ----------
    public List<Curso> listarTodos() {
        String sql = "SELECT id_curso, nome, descricao, carga_horaria, id_professor FROM curso";
        List<Curso> cursos = new ArrayList<>();

        try (Connection con = ConnectionFactory.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                cursos.add(mapear(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar cursos", e);
        }
        return cursos;
    }

    // ---------- SELECT ----------
    public Curso buscarPorId(int idCurso) {
        String sql = "SELECT id_curso, nome, descricao, carga_horaria, id_professor FROM curso WHERE id_curso = ?";
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idCurso);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar curso", e);
        }
        return null;
    }

    // ---------- SELECT ----------
    public void listarDetalhado() {
        String sql = "SELECT id_curso, nome_curso, descricao, carga_horaria, nome_professor FROM vw_curso_detalhado";
        try (Connection con = ConnectionFactory.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.printf("Curso[%d] %s (%dh) - Professor: %s%n",
                        rs.getInt("id_curso"), rs.getString("nome_curso"),
                        rs.getInt("carga_horaria"), rs.getString("nome_professor"));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar cursos detalhados", e);
        }
    }

    // ---------- UPDATE ----------
    public boolean atualizar(Curso curso) {
        String sql = "UPDATE curso SET nome = ?, descricao = ?, carga_horaria = ?, id_professor = ? WHERE id_curso = ?";
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, curso.getNome());
            ps.setString(2, curso.getDescricao());
            ps.setInt(3, curso.getCargaHoraria());
            ps.setInt(4, curso.getIdProfessor());
            ps.setInt(5, curso.getIdCurso());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar curso", e);
        }
    }

    // ---------- DELETE ----------
    public boolean excluir(int idCurso) {
        String sql = "DELETE FROM curso WHERE id_curso = ?";
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idCurso);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao excluir curso", e);
        }
    }

    // ---------- FUNCTION ----------
    public int quantidadeAlunosMatriculados(int idCurso) {
        String sql = "SELECT fn_qtd_alunos_curso(?) AS qtd";
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idCurso);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt("qtd");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao calcular quantidade de alunos", e);
        }
        return 0;
    }

    private Curso mapear(ResultSet rs) throws SQLException {
        return new Curso(
                rs.getInt("id_curso"),
                rs.getString("nome"),
                rs.getString("descricao"),
                rs.getInt("carga_horaria"),
                rs.getInt("id_professor")
        );
    }
}
