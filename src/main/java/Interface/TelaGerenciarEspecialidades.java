package Interface;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import Repositorio.RepositorioEspecialidade;
import Entidade.Especialidade;

public class TelaGerenciarEspecialidades extends JFrame {
    private static final long serialVersionUID = 1L;
    
    // Declaração dos componentes de entrada e tabela
    private JTextField tNome, tBusca;
    private JTextArea tDesc; 
    private JComboBox<String> comboFiltro; 
    private JTable tabela;
    private DefaultTableModel modelo;
    
    // Variável que guarda a especialidade selecionada para ser editada
    private Especialidade especialidadeAtual = null; 
    
    private JTabbedPane abas;

    // Definição das cores padrão do tema
    private final Color COR_AZUL = new Color(0, 102, 204);
    private final Color COR_BRANCO = Color.WHITE;

    public TelaGerenciarEspecialidades() {
        // Configurações básicas da janela
        setTitle("Gerenciar Especialidades");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        
        // Cria e adiciona o cabeçalho azul no topo
        JPanel pHeader = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 15));
        pHeader.setBackground(COR_AZUL);
        JLabel lbl = new JLabel("Especialidades");
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 24)); 
        lbl.setForeground(Color.WHITE);
        pHeader.add(lbl);
        add(pHeader, BorderLayout.NORTH);

        // Cria e configura as abas
        abas = new JTabbedPane();
        abas.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        abas.addTab(" Cadastro ", criarPainelCadastro());
        abas.addTab(" Listagem ", criarPainelListagem());
        
        add(abas, BorderLayout.CENTER);
        
        // Carrega a lista de especialidades ao iniciar
        pesquisar(); 
    }

    // Método que constrói e retorna o painel da aba de Cadastro
    private JPanel criarPainelCadastro() {
        JPanel pWrapper = new JPanel(new BorderLayout());
        pWrapper.setBackground(COR_BRANCO);

        JPanel pForm = new JPanel(new GridBagLayout());
        pForm.setBackground(COR_BRANCO);
        pForm.setBorder(BorderFactory.createTitledBorder("Dados da Especialidade"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        // Criação do campo de Nome (JTextField)
        tNome = txt();
        // Criação do campo de Descrição (JTextArea)
        tDesc = new JTextArea(4, 20); 
        tDesc.setFont(new Font("Segoe UI", 0, 14));
        
        // Cria o JScrollPane e remove a barra vertical
        JScrollPane scrollDesc = new JScrollPane(tDesc); 
        scrollDesc.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER); 

        // Criação dos botões
        JButton bSalvar = btn("SALVAR / ATUALIZAR", COR_AZUL);
        JButton bLimpar = btn("LIMPAR", new Color(150, 150, 150)); 
        
        bSalvar.addActionListener(e -> salvarOuAlterar());
        bLimpar.addActionListener(e -> limpar()); 

        // Adiciona os campos de Nome e Descrição
        adicionarCampo(pForm, gbc, 0, "Nome:", tNome);
        adicionarCampo(pForm, gbc, 1, "Descrição:", scrollDesc); 

        // Posiciona os botões Salvar e Limpar
        JPanel pBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        pBotoes.setBackground(COR_BRANCO);
        pBotoes.add(bLimpar);
        pBotoes.add(bSalvar);
        
        // Configuração de posição para mover os botões para baixo
        gbc.gridx = 1; gbc.gridy = 3; // Move para a linha 3
        gbc.fill = GridBagConstraints.NONE; 
        gbc.anchor = GridBagConstraints.EAST; 
        // Define a margem superior alta para empurrar os botões para baixo
        gbc.insets = new Insets(100, 0, 0, 0); 
        pForm.add(pBotoes, gbc);

        pWrapper.add(pForm, BorderLayout.NORTH);
        return pWrapper;
    }

    // Método que constrói e retorna o painel da aba de Listagem
    private JPanel criarPainelListagem() {
        JPanel p = new JPanel(new BorderLayout(15, 15));
        p.setBorder(new EmptyBorder(15, 15, 15, 15));
        p.setBackground(COR_BRANCO);

        // Painel para a área de busca no topo
        JPanel topo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topo.setBackground(COR_BRANCO);
        
        // Configuração do filtro de busca: APENAS NOME
        comboFiltro = new JComboBox<>(new String[]{"Nome"}); 
        estilizarCombo(comboFiltro);
        
        tBusca = txt(); 
        tBusca.setPreferredSize(new Dimension(200, 30));
        
        JButton bBusca = btn("Buscar", COR_AZUL);
        
        // Adiciona os componentes de busca ao topo
        topo.add(new JLabel("Filtrar:")); topo.add(comboFiltro); topo.add(tBusca); topo.add(bBusca);
        p.add(topo, BorderLayout.NORTH);

        // Definição do modelo da tabela e das colunas
        String[] colunas = {"ID", "Nome", "Descrição", "ID_REAL"};
        modelo = new DefaultTableModel(colunas, 0) { /**
			 * */
			private static final long serialVersionUID = 1L;

		// Torna as células não editáveis
		public boolean isCellEditable(int r, int c) { return false; } };
        tabela = new JTable(modelo);
        estilizarTabela(tabela);
        
        // Esconde a coluna ID_REAL (ID do banco)
        tabela.getColumnModel().getColumn(3).setMinWidth(0); 
        tabela.getColumnModel().getColumn(3).setMaxWidth(0);
        
        // Ajusta a largura das colunas para dar mais espaço à Descrição
        tabela.getColumnModel().getColumn(0).setPreferredWidth(50); 
        tabela.getColumnModel().getColumn(1).setPreferredWidth(150); 
        tabela.getColumnModel().getColumn(2).setPreferredWidth(300); 

        // Adiciona funcionalidade de clique duplo para editar
        tabela.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) { if (e.getClickCount() == 2) editar(); }
        });
        
        p.add(new JScrollPane(tabela), BorderLayout.CENTER);

        // Painel para os botões Editar e Excluir na parte inferior
        JPanel bot = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bot.setBackground(COR_BRANCO);
        
        JButton bEdit = btn("Editar", Color.ORANGE);
        JButton bExcluir = btn("Excluir", new Color(200, 60, 60)); 
        
        bot.add(bEdit); bot.add(bExcluir);
        p.add(bot, BorderLayout.SOUTH);

        // Adiciona os listeners para os botões de ação
        bBusca.addActionListener(e -> pesquisar());
        bEdit.addActionListener(e -> editar());
        bExcluir.addActionListener(e -> excluir());

        return p;
    }

    // --- AUXILIARES DE ESTILO E LAYOUT ---

    // Método auxiliar para criar um JTextField estilizado
    private JTextField txt() { JTextField t = new JTextField(); t.setFont(new Font("Segoe UI", 0, 14)); return t; }
    // Método auxiliar para criar um JButton estilizado
    private JButton btn(String t, Color c) { JButton b = new JButton(t); b.setBackground(c); b.setForeground(Color.WHITE); b.setFont(new Font("Segoe UI", 1, 13)); b.setFocusPainted(false); return b; }
    // Método auxiliar para estilizar um JComboBox
    private void estilizarCombo(JComboBox<?> c) { c.setBackground(Color.WHITE); c.setFont(new Font("Segoe UI", 0, 14)); }
    // Método auxiliar para estilizar a JTable
    private void estilizarTabela(JTable t) { 
        t.setRowHeight(25); 
        t.setFont(new Font("Segoe UI", 0, 13)); 
        t.getTableHeader().setFont(new Font("Segoe UI", 1, 13)); 
        t.getTableHeader().setBackground(new Color(245, 245, 245)); 
        t.setSelectionBackground(new Color(220, 230, 255)); 
        t.setSelectionForeground(Color.BLACK);
    }
    // Método auxiliar para adicionar um rótulo e componente ao GridBagLayout
    private void adicionarCampo(JPanel p, GridBagConstraints gbc, int y, String l, JComponent c) {
        gbc.gridy = y; gbc.gridx = 0; p.add(new JLabel(l), gbc);
        gbc.gridx = 1; 
        // Define altura e preenchimento específico para a Descrição (y=1)
        gbc.gridheight = (y == 1) ? 2 : 1; 
        c.setPreferredSize(new Dimension(0, (y == 1) ? 80 : 30)); 
        gbc.fill = (y == 1) ? GridBagConstraints.BOTH : GridBagConstraints.HORIZONTAL; 
        p.add(c, gbc);
        gbc.gridheight = 1; 
        gbc.fill = GridBagConstraints.HORIZONTAL; 
    }

    // --- LÓGICA CRUD ---

    // Função principal para salvar uma nova especialidade ou alterar uma existente
    private void salvarOuAlterar() {
        // Validação de campos vazios
        if (tNome.getText().trim().isEmpty() || tDesc.getText().trim().isEmpty()) { 
            JOptionPane.showMessageDialog(this, "Preencha todos os campos!", "Aviso", JOptionPane.WARNING_MESSAGE); 
            return; 
        }
        
        // Cria e preenche o objeto Especialidade com os dados do formulário
        Especialidade esp = new Especialidade();
        esp.setNome(tNome.getText());
        esp.setDescricao(tDesc.getText());
        
        try {
            // Verifica se está em modo de alteração
            if (especialidadeAtual != null) {
                esp.setId(especialidadeAtual.getId());
                new RepositorioEspecialidade().alterar(esp);
                JOptionPane.showMessageDialog(this, "Atualizado com sucesso!");
            } else {
                // Modo de salvar novo
                new RepositorioEspecialidade().salvar(esp);
                JOptionPane.showMessageDialog(this, "Salvo com sucesso!");
            }
            // Limpa o formulário e atualiza a lista após a operação
            limpar();
            pesquisar();
            
        } catch (Exception ex) {
            // Tratamento de erro de duplicidade (Nome já cadastrado)
            if (ex.getMessage() != null && ex.getMessage().contains("Duplicate entry")) {
                JOptionPane.showMessageDialog(this, "Erro: Especialidade já cadastrada!", "Duplicidade", JOptionPane.ERROR_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Erro no banco: " + ex.getMessage());
            }
        }
    }

    // Função para buscar e exibir a lista de especialidades na tabela
    private void pesquisar() {
        modelo.setRowCount(0); // Limpa as linhas da tabela
        String termo = tBusca.getText();
        
        // Chamamos o método pesquisar do repositório, que agora busca somente por Nome
        List<Especialidade> lista = new RepositorioEspecialidade().pesquisar(termo);
        if (lista != null) {
            int i = 1; // Contador para a coluna ID visual
            // Adiciona cada especialidade encontrada como uma nova linha na tabela
            for (Especialidade e : lista) {
                modelo.addRow(new Object[]{i++, e.getNome(), e.getDescricao(), e.getId()});
            }
        }
    }

    // Função para carregar os dados da linha selecionada para a aba de Cadastro para edição
    private void editar() {
        int row = tabela.getSelectedRow();
        // Verifica se alguma linha foi selecionada
        if (row == -1) { JOptionPane.showMessageDialog(this, "Selecione uma linha para editar!"); return; }
        
        // Pega o ID Real (oculto) da linha selecionada
        int id = (int) tabela.getValueAt(row, 3); 
        // Usa o novo método específico para buscar pelo ID
        List<Especialidade> lista = new RepositorioEspecialidade().pesquisarPorId(id);
        
        if (!lista.isEmpty()) {
            // Define a especialidade atual e preenche os campos do formulário
            especialidadeAtual = lista.get(0);
            tNome.setText(especialidadeAtual.getNome());
            tDesc.setText(especialidadeAtual.getDescricao());
            // Muda para a aba de cadastro
            abas.setSelectedIndex(0); 
        }
    }
    
    // Função para limpar os campos de texto e reseta a variável de controle de edição
    private void limpar() { 
        tNome.setText(""); 
        tDesc.setText(""); 
        especialidadeAtual = null; 
    }
    
    // Função para remover a especialidade selecionada do banco de dados
    private void excluir() {
        int row = tabela.getSelectedRow();
        // Verifica se alguma linha foi selecionada
        if (row == -1) { JOptionPane.showMessageDialog(this, "Selecione para excluir!"); return; }
        
        // Pega o ID Real
        int id = (int) tabela.getValueAt(row, 3); 
        // Pede confirmação ao usuário
        int confirmacao = JOptionPane.showConfirmDialog(this, "Excluir?", "Confirmação", JOptionPane.YES_NO_OPTION);
        
        if (confirmacao == JOptionPane.YES_OPTION) {
            try { 
                // Chama o repositório para exclusão
                new RepositorioEspecialidade().excluir(id); 
                // Atualiza a lista após a exclusão
                pesquisar();
                JOptionPane.showMessageDialog(this, "Especialidade excluída com sucesso!");
            } 
            catch (Exception ex) { 
                // Exibe erro se a especialidade estiver em uso (chave estrangeira)
                JOptionPane.showMessageDialog(this, "Não pode excluir: A especialidade está sendo usada por um dentista!", "Erro de Exclusão", JOptionPane.ERROR_MESSAGE); 
            }
        }
    }
}