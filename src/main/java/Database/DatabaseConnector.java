package Database;

import java.sql.Connection;
import java.sql.DriverManager;

import javax.swing.JOptionPane;
/*Essa classe é a que vai fazer a conexão entre o projeto e o banco de dados (Mysql) 
 */
public class DatabaseConnector {
    
    // APONTA PARA O BANCO DE DADOS
    private static final String URL = "jdbc:mysql://localhost:3306/clinicaodontologica?useTimezone=true&serverTimezone=UTC";
    
    private static final String USER = "oprojeto_user";
    private static final String PASS = "OProjeto@2025"; 

    public static Connection getConnection() {
        try {
        	// 1. Carrega o Driver do MySQL na memória do projeto.
            // Isso garante que o Java saiba usar a língua do MySQL.
            Class.forName("com.mysql.cj.jdbc.Driver");
            // 2. Tenta efetivamente conectar usando os dados acima.
            // Se der certo, retorna a conexão aberta para quem chamou.
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (Exception e) {
        	// 3. Tratamento de Erro: (Se o banco estiver desligado ou senha errada).
            // Ira abrir uma janela onde aparece a mensagem "Erro de conexão".
            JOptionPane.showMessageDialog(null, "Erro de Conexão:\n" + e.getMessage());
            throw new RuntimeException(e);
        }
    }
}