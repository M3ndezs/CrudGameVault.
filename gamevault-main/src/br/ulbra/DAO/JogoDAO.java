/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.ulbra.DAO;

import br.ulbra.Model.Jogo;
import br.ulbra.Model.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class JogoDAO extends AbstractDAO implements CrudRepository<Jogo> {
 private Connection con;
    public JogoDAO() throws SQLException {
        con = AbstractDAO.getConnection(); // método que retorna sua conexão JDBC
    }
    @Override
    public void salvar(Jogo j) throws SQLException {
        String sql = "INSERT INTO jogo (titulo, genero, plataforma, desenvolvedora, faixaetaria, comentario, iddousu) VALUES (?, ?, ?, ?, ?, ?,?)";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, j.getTitulo());
            ps.setString(2, j.getGenero());
            ps.setString(3, j.getPlataforma());
            ps.setString(4, j.getDesenvolvedora());
            ps.setInt(5, j.getFaixaetaria());
            ps.setString(6, j.getComentario());
            ps.setInt(7, j.getUsuario().getId());

            int affected = ps.executeUpdate();
            if (affected == 0) {
                throw new SQLException("Falha ao inserir jogo.");
            }

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    j.setId(rs.getInt(1));
                }
            }
        }
    }

    @Override
    public Jogo buscarPorId(int id) throws SQLException {
        String sql = "SELECT j.id, j.titulo, j.genero, j.plataforma, j.nota, j.comentario, u.id AS u_id, u.nome AS u_nome, u.email, u.senha FROM jogo j INNER JOIN usuario u ON j.iddousu = u.id WHERE j.id = ?";
                
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Usuario u = new Usuario(
                        rs.getInt("u_id"),
                        rs.getString("u_nome"),
                        rs.getString("email"),
                        rs.getString("senha")
                    );
                    return new Jogo(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("genero"),
                        rs.getString("plataforma"),
                        rs.getString("desenvovedora"),
                        rs.getInt("faixaetaria"),
                        rs.getString("comentario"),
                        u
                    );
                }
            }
        }
        return null;
    }

    @Override
    public List<Jogo> listar() throws SQLException {
        String sql = 
                "SELECT j.id, j.titulo, j.genero, j.plataforma, j.desenvolvedora ,j.faixaetaria, j.comentario, u.id AS u_id, u.nome AS u_nome, u.email, u.senha FROM jogo j INNER JOIN usuario u ON j.iddousu = u.id ORDER BY j.titulo"
                ;
        List<Jogo> lista = new ArrayList<>();

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Usuario u = new Usuario(
                    rs.getInt("u_id"),
                    rs.getString("u_nome"),
                    rs.getString("email"),
                    rs.getString("senha")
                );
                Jogo j = new Jogo(
                    rs.getInt("id"),
                    rs.getString("titulo"),
                    rs.getString("genero"),
                    rs.getString("plataforma"),
                    rs.getString("desenvolvedora"),
                    rs.getInt("faixaetaria"),
                    rs.getString("comentario"),
                    u
                );
                lista.add(j);
            }
        }
        return lista;
    }

    @Override
    public void atualizar(Jogo j) throws SQLException {
        String sql = "UPDATE jogo SET titulo = ?, genero = ?, plataforma = ?, desenvolvedora = ?, faixaetaria =?, comentario = ?, iddousu = ? WHERE id = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, j.getTitulo());
            ps.setString(2, j.getGenero());
            ps.setString(3, j.getPlataforma());
            ps.setString(4, j.getDesenvolvedora());
            ps.setInt(5, j.getFaixaetaria());
            ps.setString(6, j.getComentario());
            ps.setInt(7, j.getUsuario().getId());
            ps.setInt(8, j.getId());

            ps.executeUpdate();
        }
    }

    @Override
    public void remover(int id) throws SQLException {
        String sql = "DELETE FROM jogo WHERE id = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
