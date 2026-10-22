package Interface; 
/*
 * Classe Principal (Main) do sistema.
 * É a classe responsável por iniciar a aplicação.
 */
public class SistemaClinica {
    public static void main(String[] args) {
    	// Instancia a tela de Login e a torna visível na tela.
        // Isso garante que a primeira coisa que o usuário veja seja a autenticação.
        new TelaLogin().setVisible(true);
    }
}
