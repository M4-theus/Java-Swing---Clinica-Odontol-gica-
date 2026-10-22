package Interface;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;

public class TelaMenuPrincipal extends JFrame {
    
    private static final long serialVersionUID = 1L;

    // Definição das cores padrão do tema
    private final Color COR_AZUL = new Color(0, 102, 204); 
    private final Color COR_AZUL_ESCURO = new Color(0, 70, 150); 
    private final Color COR_FUNDO_CLARO = new Color(245, 245, 245); 
    private final Color COR_SAIR = new Color(200, 60, 60); 

    // Painel que representa a área principal (Dashboard)
    private JPanel pConteudoPrincipal; 

    public TelaMenuPrincipal() {
        // Configurações básicas da janela
        setTitle("Menu Principal - Clínica Odontológica");
        setSize(1024, 768);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Inicia a tela maximizada
        setLayout(new BorderLayout());
        
        // --- 1. CABEÇALHO SUPERIOR ---
        JPanel pHeader = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        pHeader.setBackground(COR_AZUL);
        JLabel lblTitulo = new JLabel("CLÍNICA ODONTOLÓGICA");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 28)); 
        lblTitulo.setForeground(Color.WHITE);
        pHeader.add(lblTitulo);
        add(pHeader, BorderLayout.NORTH);

        // --- 2. PAINEL CENTRAL (Sidebar + Conteúdo) ---
        JPanel pMain = new JPanel(new BorderLayout());
        add(pMain, BorderLayout.CENTER);

        // --- 3. SIDEBAR (MENU LATERAL) ---
        JPanel pSidebar = new JPanel();
        pSidebar.setLayout(new BoxLayout(pSidebar, BoxLayout.Y_AXIS));
        pSidebar.setBackground(COR_AZUL_ESCURO);
        pSidebar.setPreferredSize(new Dimension(220, 0));
        pSidebar.setBorder(new EmptyBorder(10, 10, 10, 10));

        // Painel que agrupa os botões de gerenciamento
        JPanel pMenuBotoes = new JPanel();
        pMenuBotoes.setLayout(new BoxLayout(pMenuBotoes, BoxLayout.Y_AXIS));
        pMenuBotoes.setBackground(COR_AZUL_ESCURO);

        // Botão Gerenciar Especialidades
        JButton btnEspecialidades = criarBotaoMenu("Gerenciar Especialidades", COR_AZUL_ESCURO);
        btnEspecialidades.addActionListener(e -> {
            // Ação: Tenta abrir a Tela de Gerenciamento de Especialidades
            try {
                new TelaGerenciarEspecialidades().setVisible(true);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro ao abrir Especialidades: " + ex.getMessage(), "Erro Crítico", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        // Botão Gerenciar Dentistas
        JButton btnDentistas = criarBotaoMenu("Gerenciar Dentistas", COR_AZUL_ESCURO);
        btnDentistas.addActionListener(e -> {
            // Ação: Tenta abrir a Tela de Gerenciamento de Dentistas
            try {
                new TelaGerenciarDentistas().setVisible(true);
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "ERRO CRÍTICO NA INICIALIZAÇÃO DE DENTISTAS:\n" + ex.getMessage(), "Falha ao Abrir", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        // Adiciona os botões de gerenciamento ao painel de botões
        pMenuBotoes.add(btnEspecialidades);
        pMenuBotoes.add(Box.createVerticalStrut(5));
        pMenuBotoes.add(btnDentistas);
        
        pSidebar.add(pMenuBotoes);
        
        // Espaçador que empurra o botão Sair para baixo
        pSidebar.add(Box.createVerticalGlue()); 

        // Botão SAIR (Destacado no rodapé da Sidebar)
        JButton btnSair = criarBotaoMenu("SAIR DO SISTEMA", COR_SAIR);
        btnSair.addActionListener(e -> System.exit(0)); // Ação: Encerra a aplicação
        pSidebar.add(btnSair);

        pMain.add(pSidebar, BorderLayout.WEST);

        // --- 4. CONTEÚDO PRINCIPAL (Dashboard Vazio) ---
        pConteudoPrincipal = new JPanel(new GridBagLayout()); // Usado para centralizar o texto
        pConteudoPrincipal.setBackground(COR_FUNDO_CLARO);
        pConteudoPrincipal.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Rótulo para indicar que esta é a área de Dashboard
        JLabel lblBemVindo = new JLabel("Dashboard | Utilize o Menu Lateral", SwingConstants.CENTER);
        lblBemVindo.setFont(new Font("Segoe UI", Font.BOLD, 30));
        lblBemVindo.setForeground(Color.LIGHT_GRAY);
        pConteudoPrincipal.add(lblBemVindo);

        pMain.add(pConteudoPrincipal, BorderLayout.CENTER);
    }
    
    // Método auxiliar para criar os botões da Sidebar com estilo
    private JButton criarBotaoMenu(String texto, Color corFundo) {
        JButton btn = new JButton(texto);
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setForeground(Color.WHITE);
        btn.setBackground(corFundo); 
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR)); // Altera o cursor para indicar que é clicável
        btn.setMaximumSize(new Dimension(200, 40)); 
        btn.setMinimumSize(new Dimension(200, 40));
        btn.setPreferredSize(new Dimension(200, 40));
        
        // Adiciona o efeito Hover
        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                // Muda a cor do texto para amarelo ao passar o mouse
                btn.setForeground(Color.YELLOW);
            }
            @Override
            public void mouseExited(MouseEvent e) {
                // Restaura a cor do texto ao sair o mouse
                btn.setForeground(Color.WHITE);
            }
        });
        
        return btn;
    }
}