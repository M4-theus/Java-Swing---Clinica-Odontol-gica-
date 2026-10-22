package Repositorio;
import java.sql.*;
import Database.DatabaseConnector;

public class RepositorioUsuario {
    // Método para verificar se um usuário e senha são válidos no banco de dados
    public boolean validarLogin(String usuario, String senha) {
        // Query SQL que busca um usuário pelo username, compara a senha usando a função de hash SHA256 do banco e verifica se a conta está ativa (ativo = 1)
        String sql = "SELECT * FROM usuario WHERE username = ? AND senha_hash = SHA2(?, 256) AND ativo = 1";
        
        // Uso try-with-resources para garantir que a conexão (conn) e o statement (stmt) sejam fechados automaticamente
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            // Define o primeiro parâmetro (?) da query com o nome de usuário fornecido
            stmt.setString(1, usuario);
            // Define o segundo parâmetro (?) da query com a senha fornecida, que será hasheada pelo banco
            stmt.setString(2, senha);
            
            // Executa a consulta e armazena o resultado
            ResultSet rs = stmt.executeQuery();
            
            // Retorna true se houver pelo menos uma linha no resultado (login válido), ou false caso contrário
            return rs.next();
            
        } catch (Exception e) { 
            // Em caso de qualquer erro (ex: falha de conexão, erro na query), o login é considerado inválido e retorna false
            return false; 
        }
    }
}