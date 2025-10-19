package br.ulbra.Controller;

import br.ulbra.DAO.UsuarioDAO;
import br.ulbra.Model.Usuario;
import java.sql.SQLException;
import java.util.List;

public class UsuarioController {

    private final UsuarioDAO dao;

    // Injeção de dependência — mais testável e flexível
    public UsuarioController() {
        this.dao = new UsuarioDAO();
    }

    public UsuarioController(UsuarioDAO dao) {
        this.dao = dao;
    }

    public void salvar(Usuario u) throws SQLException {
        dao.salvar(u);
    }

    public Usuario buscar(int id) throws SQLException {
        return dao.buscarPorId(id);
    }

    public List<Usuario> listar() throws SQLException {
        return dao.listar();
    }

    public void atualizar(Usuario u) throws SQLException {
        if (u == null) {
            throw new IllegalArgumentException("Usuário não pode ser nulo.");
        }
        if (u.getId() <= 0) {
            throw new IllegalArgumentException("ID inválido.");
        }
        dao.atualizar(u);
    }

    public void remover(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido para remoção.");
        }
        dao.remover(id);
    }

    /**
     * Autentica um usuário (login no sistema)
     * @throws java.sql.SQLException
     */
    public Usuario autenticar(String email, String senha) throws SQLException {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("E-mail é obrigatório!");
        }
        if (senha == null || senha.trim().isEmpty()) {
            throw new IllegalArgumentException("Senha é obrigatória!");
        }

        Usuario autenticado = dao.autenticar(email.trim(), senha);
        if (autenticado == null) {
            throw new SQLException("E-mail ou senha inválidos!");
        }

        return autenticado;
    }

    /**
     * Verifica se há ao menos um usuário cadastrado
     * @return 
     */
    public boolean existeUsuarios() throws SQLException {
        return !dao.listar().isEmpty();
    }
}
