package com.escola.dao;

import com.escola.db.ConnectionFactory;
import com.escola.model.Aluno;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlunoDAO {

    // ---------- INSERT ----------
    public int cadastrar(String nome, String cpf, Date dataNascimento) {
        String sql = "{CALL sp_cadastrar_aluno(?, ?, ?, ?)}";
        try (Connection con = ConnectionFactory.getConnection();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setString(1, nome);
            cs.setString(2, cpf);
            cs.setDate(3, dataNascimento);
            cs.registerOutParameter(4, Types.INTEGER);

            cs.execute();
            return cs.getInt(4);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao cadastrar aluno", e);
        }
    }

    // ---------- SELECT ----------
    public List<Aluno> listarTodos() {
        String sql = "SELECT id_aluno, nome, cpf, data_nascimento FROM vw_aluno";
        List<Aluno> alunos = new ArrayList<>();

        try (Connection con = ConnectionFactory.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                alunos.add(mapear(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar alunos", e);
        }
        return alunos;
    }

    // ---------- SELECT ----------
    public Aluno buscarPorId(int idAluno) {
        String sql = "SELECT id_aluno, nome, cpf, data_nascimento FROM vw_aluno WHERE id_aluno = ?";
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idAluno);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar aluno", e);
        }
        return null;
    }

    // ---------- UPDATE  ----------
    public boolean atualizar(Aluno aluno) {
        String sql = "UPDATE pessoa SET nome = ?, cpf = ?, data_nascimento = ? WHERE id_pessoa = ?";
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, aluno.getNome());
            ps.setString(2, aluno.getCpf());
            ps.setDate(3, Date.valueOf(aluno.getDataNascimento()));
            ps.setInt(4, aluno.getIdAluno());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar aluno", e);
        }
    }

    // ---------- DELETE ----------
    public boolean excluir(int idAluno) {
        String sql = "DELETE FROM pessoa WHERE id_pessoa = ?";
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idAluno);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao excluir aluno: " + e.getMessage(), e);
        }
    }

    private Aluno mapear(ResultSet rs) throws SQLException {
        return new Aluno(
                rs.getInt("id_aluno"),
                rs.getString("nome"),
                rs.getString("cpf"),
                rs.getDate("data_nascimento").toLocalDate()
        );
    }
}
