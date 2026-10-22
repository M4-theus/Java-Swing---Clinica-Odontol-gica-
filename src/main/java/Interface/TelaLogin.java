package Interface;

import javax.swing.*;
import java.awt.*;
import javax.swing.border.EmptyBorder;
import Repositorio.RepositorioUsuario;
import java.util.ResourceBundle;
import java.util.Locale;

public class TelaLogin extends JFrame {
    private static final long serialVersionUID = 1L;
    
    // Declaração dos componentes de rótulos, campos de texto, botão e idioma
    private JLabel lblUser, lblPass;
    private JTextField txtUser;
    private JPasswordField txtPass;
    private JButton btnLogin;
    private JComboBox<String> comboIdioma;
    
    // Variável que guarda o título principal da tela para que eu possa traduzi-lo
    private JLabel lblTitulo;
    
    // Configura o Locale inicial para Português (Brasil)
    private Locale currentLocale = new Locale.Builder().setLanguage("pt").setRegion("BR").build(); 

    // Definição das cores padrão do tema
    private final Color COR_AZUL = new Color(0, 102, 204);
    private final Color COR_FUNDO = new Color(240, 242, 245); 

    public TelaLogin() {
        // Configurações iniciais da janela
        setTitle("Login - Clínica");
        setSize(600, 500);
        setMinimumSize(new Dimension(400, 450));
        setLocationRelativeTo(null); 
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        
        // Define a cor de fundo e o layout principal para centralizar o cartão
        getContentPane().setBackground(COR_FUNDO);
        setLayout(new GridBagLayout()); 

        // Cria o painel principal de login (o "Cartão")
        JPanel pCard = new JPanel();
        pCard.setLayout(new BoxLayout(pCard, BoxLayout.Y_AXIS));
        pCard.setBackground(Color.WHITE);
        // Aplica borda e padding no cartão
        pCard.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            new EmptyBorder(30, 50, 30, 50)
        ));
        pCard.setPreferredSize(new Dimension(380, 400)); 

        // Cria e estiliza o título principal da tela
        lblTitulo = new JLabel("Acesso ao Sistema");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitulo.setForeground(COR_AZUL);
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Cria e estiliza os componentes de entrada
        lblUser = criarLabel("Usuário:");
        txtUser = criarCampoTexto();
        
        lblPass = criarLabel("Senha:");
        txtPass = criarCampoSenha();
        
        // Cria e estiliza o botão de Login
        btnLogin = new JButton("ENTRAR");
        estilizarBotao(btnLogin);
        btnLogin.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Cria e configura o ComboBox de seleção de idioma
        String[] idiomas = {"Português (BR)", "English (US)"};
        comboIdioma = new JComboBox<>(idiomas);
        comboIdioma.setBackground(Color.WHITE);
        comboIdioma.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        comboIdioma.setMaximumSize(new Dimension(150, 30));
        comboIdioma.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Adiciona os componentes ao Cartão, usando Box.createVerticalStrut para espaçamento
        pCard.add(lblTitulo);
        pCard.add(Box.createVerticalStrut(30));
        
        pCard.add(lblUser);
        pCard.add(Box.createVerticalStrut(5));
        pCard.add(txtUser);
        pCard.add(Box.createVerticalStrut(15));
        
        pCard.add(lblPass);
        pCard.add(Box.createVerticalStrut(5));
        pCard.add(txtPass);
        pCard.add(Box.createVerticalStrut(25));
        
        pCard.add(btnLogin);
        pCard.add(Box.createVerticalStrut(20));
        pCard.add(comboIdioma);

        // Adiciona o cartão ao JFrame, centralizando-o
        add(pCard); 

        // Configura os listeners dos componentes
        configurarAcoes();
        // Carrega os textos iniciais no idioma padrão
        updateTexts(currentLocale);
    }

    // Método de organização que eu deixo para ações não implementadas
    @SuppressWarnings("unused")
	private void configuringAcoes() {  }

    // Configura os listeners para os botões e combo box
    private void configurarAcoes() {
        // Listener para mudar o idioma quando o ComboBox for alterado
        comboIdioma.addActionListener(e -> {
            String lang = (comboIdioma.getSelectedIndex() == 0) ? "pt" : "en";
            String country = (comboIdioma.getSelectedIndex() == 0) ? "BR" : "US";
            currentLocale = new Locale.Builder().setLanguage(lang).setRegion(country).build();
            updateTexts(currentLocale); // Chama a função que atualiza os textos
        });

        // Listener para o botão de Login
        btnLogin.addActionListener(e -> {
            RepositorioUsuario dao = new RepositorioUsuario();
            // Tenta validar o login no repositório
            if (dao.validarLogin(txtUser.getText(), new String(txtPass.getPassword()))) {
                try {
                    // Exibe mensagem de sucesso de acordo com o idioma
                    String msg = ResourceBundle.getBundle("messages", currentLocale).getString("msg.welcome");
                    JOptionPane.showMessageDialog(this, msg);
                } catch(Exception ex) {}
                
                // Abre a tela principal e fecha a de login
                new TelaMenuPrincipal().setVisible(true);
                dispose();
            } else {
                try {
                    // Exibe mensagem de erro de login de acordo com o idioma
                    String msg = ResourceBundle.getBundle("messages", currentLocale).getString("msg.invalid");
                    JOptionPane.showMessageDialog(this, msg, "Erro", JOptionPane.ERROR_MESSAGE);
                } catch(Exception ex) { JOptionPane.showMessageDialog(this, "Login Inválido"); } // Mensagem de fallback
            }
        });
    }

    // Método auxiliar para criar e estilizar um JLabel
    private JLabel criarLabel(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lbl.setForeground(Color.DARK_GRAY);
        lbl.setAlignmentX(Component.CENTER_ALIGNMENT); 
        return lbl;
    }
    // Método auxiliar para criar e estilizar um JTextField
    private JTextField criarCampoTexto() {
        JTextField t = new JTextField();
        t.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        t.setMaximumSize(new Dimension(300, 35));
        t.setAlignmentX(Component.CENTER_ALIGNMENT); 
        return t;
    }
    // Método auxiliar para criar e estilizar um JPasswordField
    private JPasswordField criarCampoSenha() {
        JPasswordField t = new JPasswordField();
        t.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        t.setMaximumSize(new Dimension(300, 35));
        t.setAlignmentX(Component.CENTER_ALIGNMENT); 
        return t;
    }
    // Método auxiliar para aplicar o estilo padrão no botão principal
    private void estilizarBotao(JButton btn) {
        btn.setBackground(COR_AZUL);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setMaximumSize(new Dimension(300, 40));
    }
    // Método que atualiza todos os textos da interface conforme o Locale selecionado
    private void updateTexts(Locale locale) {
        try {
            // Carrega o pacote de recursos ("messages") para o Locale atual
            ResourceBundle bundle = ResourceBundle.getBundle("messages", locale);
            
            // Atualiza o título principal do cartão
            lblTitulo.setText(bundle.getString("title.access"));
            
            // Atualiza o título da janela
            setTitle(bundle.getString("title.access"));
            
            // Atualiza os rótulos e o texto do botão usando as chaves
            lblUser.setText(bundle.getString("user.label"));
            lblPass.setText(bundle.getString("password.label"));
            btnLogin.setText(bundle.getString("button.login").toUpperCase());
        } catch (Exception e) {}
    }
}