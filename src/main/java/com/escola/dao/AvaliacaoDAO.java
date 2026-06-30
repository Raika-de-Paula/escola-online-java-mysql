package com.escola.dao;

import com.escola.db.ConnectionFactory;
import com.escola.model.Avaliacao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AvaliacaoDAO {

    // ---------- INSERT ----------
    public int lancar(int idAluno, int idCurso, double nota) {
        String sql = "{CALL sp_lancar_avaliacao(?, ?, ?, ?)}";
        try (Connection con = ConnectionFactory.getConnection();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, idAluno);
            cs.setInt(2, idCurso);
            cs.setBigDecimal(3, java.math.BigDecimal.valueOf(nota));
            cs.registerOutParameter(4, Types.INTEGER);

            cs.execute();
            return cs.getInt(4);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao lancar avaliacao: " + e.getMessage(), e);
        }
    }

    // ---------- SELECT  ----------
    public List<Avaliacao> listarTodas() {
        String sql = "SELECT id_avaliacao, data_avaliacao, nota, id_aluno, id_curso FROM avaliacao";
        List<Avaliacao> avaliacoes = new ArrayList<>();

        try (Connection con = ConnectionFactory.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                avaliacoes.add(mapear(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar avaliacoes", e);
        }
        return avaliacoes;
    }

    // ---------- SELECT ----------
    public void listarMedias() {
        String sql = "SELECT nome_aluno, nome_curso, media, qtd_avaliacoes FROM vw_media_aluno_curso";
        try (Connection con = ConnectionFactory.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.printf("%s - %s: media=%.2f (%d avaliacoes)%n",
                        rs.getString("nome_aluno"), rs.getString("nome_curso"),
                        rs.getDouble("media"), rs.getInt("qtd_avaliacoes"));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar medias", e);
        }
    }

    // ---------- FUNCTION ----------
    public String situacaoAluno(int idAluno, int idCurso) {
        String sql = "SELECT fn_situacao_aluno(?, ?) AS situacao";
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idAluno);
            ps.setInt(2, idCurso);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getString("situacao");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao calcular situacao do aluno", e);
        }
        return "DESCONHECIDA";
    }

    // ---------- UPDATE ----------
    public boolean atualizarNota(int idAvaliacao, double novaNota) {
        String sql = "UPDATE avaliacao SET nota = ? WHERE id_avaliacao = ?";
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, novaNota);
            ps.setInt(2, idAvaliacao);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar nota", e);
        }
    }

    // ---------- DELETE ----------
    public boolean excluir(int idAvaliacao) {
        String sql = "DELETE FROM avaliacao WHERE id_avaliacao = ?";
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idAvaliacao);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao excluir avaliacao", e);
        }
    }

    private Avaliacao mapear(ResultSet rs) throws SQLException {
        return new Avaliacao(
                rs.getInt("id_avaliacao"),
                rs.getDate("data_avaliacao").toLocalDate(),
                rs.getDouble("nota"),
                rs.getInt("id_aluno"),
                rs.getInt("id_curso")
        );
    }
}
