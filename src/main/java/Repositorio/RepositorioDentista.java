package Repositorio;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import Database.DatabaseConnector;
import Entidade.Dentista;
import Entidade.Especialidade;

public class RepositorioDentista {

   
    // Método para inserir um novo dentista no banco de dados (CREATE)
    public void salvar(Dentista d) throws Exception {
        String sql = "INSERT INTO dentista (nome, email, valor_consulta, cro, especialidade_id, cpf) VALUES (?, ?, ?, ?, ?, ?)";
        
        // Uso try-with-resources para garantir o fechamento da conexão e statement.
        // A exceção é propagada (throws Exception) para que a tela trate e mostre o erro.
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            // Atribui os valores do objeto Dentista aos placeholders da query
            stmt.setString(1, d.getNome());
            stmt.setString(2, d.getEmail());
            stmt.setDouble(3, d.getValorConsulta());
            stmt.setInt(4, d.getCro());
            stmt.setInt(5, d.getEspecialidade().getId());
            stmt.setString(6, d.getCpf());
            
            // Executa o comando SQL de inserção
            stmt.execute();
        }
    }
    
    // Método para atualizar um dentista existente no banco de dados (UPDATE)
    public void alterar(Dentista d) throws Exception {
        String sql = "UPDATE dentista SET nome=?, email=?, valor_consulta=?, cro=?, especialidade_id=?, cpf=? WHERE id=?";
        
        // Uso try-with-resources e propago a exceção para o caller
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            // Atribui os novos valores do objeto Dentista aos placeholders
            stmt.setString(1, d.getNome());
            stmt.setString(2, d.getEmail());
            stmt.setDouble(3, d.getValorConsulta());
            stmt.setInt(4, d.getCro());
            stmt.setInt(5, d.getEspecialidade().getId());
            stmt.setString(6, d.getCpf());
            // O último parâmetro é o ID para identificar qual registro atualizar
            stmt.setInt(7, d.getId());
            
            // Executa o comando SQL de atualização
            stmt.execute();
        }
    }

    // Método para buscar dentistas no banco de dados com filtro (READ)
    public List<Dentista> pesquisar(String termo, String tipo) {
        // Inicializa uma lista vazia para armazenar os resultados
        List<Dentista> lista = new ArrayList<>();
        
        // Define a coluna de busca padrão como nome
        String coluna = "d.nome"; 
        // Verifica o tipo de busca selecionado e ajusta a coluna
        if (tipo != null) {
            if (tipo.equals("CPF")) coluna = "d.cpf";
            else if (tipo.equals("CRO")) coluna = "d.cro";
        }

        // Monta a query SQL, fazendo JOIN com a tabela de especialidade para trazer o nome da especialidade
        String sql = "SELECT d.*, e.NomeEspecialidade as nome_esp FROM dentista d " +
                     "JOIN especialidade e ON d.especialidade_id = e.IdEspecialidade " +
                     "WHERE " + coluna + " LIKE ?";
        
        // Executa a busca e mapeia os resultados
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            // Define o parâmetro de busca, usando % para pesquisar por partes do termo (LIKE)
            stmt.setString(1, "%" + termo + "%");
            ResultSet rs = stmt.executeQuery();
            
            // Itera sobre o ResultSet e cria os objetos Dentista
            while (rs.next()) {
                // Cria o objeto Especialidade e preenche com os dados do JOIN
                Especialidade esp = new Especialidade();
                esp.setId(rs.getInt("especialidade_id"));
                esp.setNome(rs.getString("nome_esp"));
                
                // Cria o objeto Dentista e preenche todos os seus atributos
                Dentista d = new Dentista();
                d.setId(rs.getInt("id"));
                d.setNome(rs.getString("nome"));
                d.setCpf(rs.getString("cpf"));
                d.setCro(rs.getInt("cro"));
                d.setValorConsulta(rs.getDouble("valor_consulta"));
                d.setEmail(rs.getString("email"));
                // Atribui o objeto Especialidade ao Dentista
                d.setEspecialidade(esp);
                
                // Adiciona o dentista preenchido à lista
                lista.add(d);
            }
        } catch (Exception ex) { 
            // Em caso de erro, imprime no console (System.err) e a lista vazia será retornada
            System.err.println("Erro ao buscar: " + ex.getMessage());
        }
        
        // Retorna a lista de dentistas (vazia se der erro)
        return lista; 
    }
    
    // Método para remover um dentista pelo ID (DELETE)
    public void excluir(int id) throws Exception {
        String sql = "DELETE FROM dentista WHERE id = ?";
        // Uso try-with-resources e propago a exceção (p. ex., erro de chave estrangeira)
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            // Define o ID do dentista a ser excluído
            stmt.setInt(1, id);
            // Executa o comando de exclusão
            stmt.execute();
        }
    }
}