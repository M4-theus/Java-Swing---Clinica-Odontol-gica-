package Repositorio;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import Database.DatabaseConnector;
import Entidade.Especialidade;

public class RepositorioEspecialidade {

    // Método para salvar uma nova especialidade no banco (CREATE)
    public void salvar(Especialidade e) throws Exception {
        String sql = "INSERT INTO especialidade (NomeEspecialidade, descricao) VALUES (?, ?)";
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, e.getNome());
            stmt.setString(2, e.getDescricao());
            stmt.execute();
        }
    }

    // Método para alterar uma especialidade existente no banco (UPDATE)
    public void alterar(Especialidade e) throws Exception {
        String sql = "UPDATE especialidade SET NomeEspecialidade=?, descricao=? WHERE IdEspecialidade=?";
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, e.getNome());
            stmt.setString(2, e.getDescricao());
            stmt.setInt(3, e.getId());
            stmt.execute();
        }
    }
    
    // Método que busca uma especialidade pelo seu ID (uso interno na edição)
    public List<Especialidade> pesquisarPorId(int id) {
        return pesquisarGeral(String.valueOf(id), "ID");
    }

    // Método principal de busca, que agora busca sempre pelo Nome (READ)
    public List<Especialidade> pesquisar(String termo) {
        return pesquisarGeral(termo, "Nome");
    }

    // Método interno que contém a lógica real de acesso ao banco
    private List<Especialidade> pesquisarGeral(String termo, String tipo) {
        // Inicializa a lista de resultados
        List<Especialidade> lista = new ArrayList<>();
        String sql;

        // Define se a query será por ID (busca exata) ou por Nome (busca parcial)
        if (tipo.equals("ID")) {
            sql = "SELECT * FROM especialidade WHERE IdEspecialidade = ?";
        } else {
            sql = "SELECT * FROM especialidade WHERE NomeEspecialidade LIKE ?";
        }

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            // Configura o parâmetro da busca no PreparedStatement
            if (tipo.equals("ID")) {
                // Checa se o termo é um número antes de buscar por ID
                if (!termo.matches("\\d+")) return lista; 
                stmt.setInt(1, Integer.parseInt(termo));
            } else {
                // Configura a busca LIKE para Nome
                stmt.setString(1, "%" + termo + "%");
            }
            
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                // Mapeia os dados do ResultSet para o objeto Especialidade
                Especialidade e = new Especialidade();
                e.setId(rs.getInt("IdEspecialidade"));
                e.setNome(rs.getString("NomeEspecialidade"));
                e.setDescricao(rs.getString("descricao"));
                lista.add(e);
            }
        } catch (Exception ex) { 
            // Em caso de erro de banco, imprime no console
            System.err.println("Erro ao buscar especialidades no banco: " + ex.getMessage());
        }
        return lista;
    }


    // Método para listar todas as especialidades (chama a busca por Nome com termo vazio)
    public List<Especialidade> listar() {
        return pesquisarGeral("", "Nome");
    }
    
    // Método para excluir uma especialidade do banco (DELETE)
    public void excluir(int id) throws Exception {
        String sql = "DELETE FROM especialidade WHERE IdEspecialidade = ?";
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.execute();
        }
    }
}