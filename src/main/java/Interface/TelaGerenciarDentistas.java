package Interface;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.MaskFormatter;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import Repositorio.*;
import Entidade.*;

public class TelaGerenciarDentistas extends JFrame {
    private static final long serialVersionUID = 1L;
    
    // Declaração dos componentes principais da tela
    private JComboBox<Especialidade> comboEsp; 
    private JComboBox<String> comboFiltro; 
    private JTextField tNome, tCro, tValor, tEmail, tBusca; 
    private JFormattedTextField tCpf; 
    private JTable tabela; 
    private DefaultTableModel modelo; 
    private Dentista dentistaAtual = null; 
    private JPanel pContainerBusca; 
    private JTabbedPane abas; 
    private JButton bSalvar; 
    private JButton bLimpar; 

    // Definição das cores padrão do tema
    private final Color COR_AZUL_PRINCIPAL = new Color(0, 102, 204); 
    private final Color COR_BRANCO_FUNDO = Color.WHITE; 
    private final Color COR_CINZA_CLARO = new Color(240, 240, 240); 
    private final Color COR_CINZA_BOTAO = new Color(120, 120, 120); 

    // Construtor: Inicializa a janela e monta a interface
    public TelaGerenciarDentistas() {
        // Configurações iniciais da janela
        setTitle("Gerenciamento de Dentistas");
        setSize(1000, 750); 
        setLocationRelativeTo(null); 
        setLayout(new BorderLayout());
        
        // Cria e estiliza o cabeçalho superior azul
        JPanel pHeader = new JPanel(new FlowLayout(FlowLayout.LEFT, 30, 20));
        pHeader.setBackground(COR_AZUL_PRINCIPAL);
        JLabel lbl = new JLabel("Cadastro e Listagem de Dentistas");
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 28)); 
        lbl.setForeground(COR_BRANCO_FUNDO);
        pHeader.add(lbl);
        add(pHeader, BorderLayout.NORTH);
        
        // Cria o painel de abas e adiciona as abas de Cadastro e Pesquisa
        abas = new JTabbedPane();
        abas.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        abas.addTab(" Cadastro", criarPainelCadastro());
        abas.addTab(" Pesquisa/Listagem", criarPainelPesquisa());
        add(abas, BorderLayout.CENTER);
        
        // Carrega a lista de dentistas ao iniciar
        try { pesquisar(); } catch (Exception e) { e.printStackTrace(); }
        
        setVisible(true); 
    }

    // --- PAINEL DE CADASTRO (Aba 1) ---
    // Método que monta e retorna o painel de cadastro
    private JPanel criarPainelCadastro() {
        // Painel principal para centralizar o formulário
        JPanel pPrincipal = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 30)); 
        pPrincipal.setBackground(COR_BRANCO_FUNDO); 
        
        // Painel que contém os campos organizados em GridBagLayout
        JPanel pForm = new JPanel(new GridBagLayout());
        pForm.setBackground(COR_BRANCO_FUNDO);
        pForm.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(180, 180, 180), 0), 
            new EmptyBorder(0, 120, 0, 120) 
        ));

        // Rótulo principal do formulário
        JLabel lblDados = new JLabel("Dados do Dentista");
        lblDados.setFont(new Font("Segoe UI", Font.BOLD, 18)); 
        lblDados.setForeground(COR_AZUL_PRINCIPAL);
        lblDados.setBorder(new EmptyBorder(0, 0, 25, 0)); 

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 10, 15, 10); 
        gbc.fill = GridBagConstraints.HORIZONTAL; 
        gbc.weightx = 1.0; 
        
        // Inicializa e configura os campos de texto
        tNome = criarCampoTexto();
        tNome.addKeyListener(new KeyAdapter() { public void keyTyped(KeyEvent e) { if(Character.isDigit(e.getKeyChar())) e.consume(); }});
        
        tCro = criarCampoTexto(); 
        configurarCampoNumerico(tCro, 6); 
        
        // Cria o campo CPF com máscara
        tCpf = new JFormattedTextField(); 
        try { tCpf = new JFormattedTextField(new MaskFormatter("###.###.###-##")); } catch (Exception e) {}
        tCpf.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        
        tValor = criarCampoTexto(); 
        tEmail = criarCampoTexto();

        // Cria e preenche o combo box de especialidades
        comboEsp = new JComboBox<>(); 
        comboEsp.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        try { new RepositorioEspecialidade().listar().forEach(e -> comboEsp.addItem(e)); } catch(Exception e) {}

        
        // 1. Adiciona o rótulo principal
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.WEST; gbc.fill = GridBagConstraints.NONE;
        
        // Ajuste de Alinhamento: Adiciona o rótulo principal
        lblDados.setBorder(new EmptyBorder(0, 0, 25, 0)); 
        pForm.add(lblDados, gbc);
        
        // 2. Posiciona os campos no grid do formulário
        gbc.gridwidth = 1;
        gbc.insets = new Insets(10, 10, 10, 10); 
        adicionarCampoGrid(pForm, gbc, 1, "Nome:", tNome); 
        adicionarCampoGrid(pForm, gbc, 2, "CPF:", tCpf);
        adicionarCampoGrid(pForm, gbc, 3, "CRO:", tCro); 
        adicionarCampoGrid(pForm, gbc, 4, "Valor (R$):", tValor);
        adicionarCampoGrid(pForm, gbc, 5, "Email:", tEmail); 
        adicionarCampoGrid(pForm, gbc, 6, "Especialidade:", comboEsp);

        // --- RODAPÉ DE BOTÕES ---
        JPanel pBotoesRodape = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        pBotoesRodape.setBackground(COR_BRANCO_FUNDO);
        
        // Botão Limpar
        bLimpar = criarBotao("LIMPAR", COR_CINZA_BOTAO);
        bLimpar.setPreferredSize(new Dimension(150, 45)); 
        bLimpar.addActionListener(e -> limpar());
        
        // Botão Salvar
        bSalvar = criarBotao("SALVAR / ATUALIZAR", COR_AZUL_PRINCIPAL);
        bSalvar.setPreferredSize(new Dimension(200, 45)); 
        bSalvar.addActionListener(e -> salvarOuAlterar()); 
        
        pBotoesRodape.add(bLimpar);
        pBotoesRodape.add(bSalvar);
        
        // 3. Posiciona o rodapé de botões
        gbc.gridx = 0; gbc.gridy = 7; gbc.gridwidth = 2; 
        gbc.fill = GridBagConstraints.HORIZONTAL; 
        gbc.anchor = GridBagConstraints.SOUTH;
        gbc.insets = new Insets(50, 0, 0, 0); 
        pForm.add(pBotoesRodape, gbc);
        
        pPrincipal.add(pForm); 
        
        return pPrincipal;
    }

    // --- PAINEL DE PESQUISA (Aba 2) ---
    // Método que monta e retorna o painel de pesquisa e listagem
    private JPanel criarPainelPesquisa() {
        JPanel p = new JPanel(new BorderLayout(15, 15));
        p.setBackground(COR_CINZA_CLARO);
        p.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Painel de busca no topo
        JPanel topo = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        topo.setBackground(COR_CINZA_CLARO);
        comboFiltro = new JComboBox<>(new String[]{"Nome", "CPF", "CRO"});
        estilizarCombo(comboFiltro);
        
        pContainerBusca = new JPanel(new BorderLayout()); 
        pContainerBusca.setBackground(COR_CINZA_CLARO);
        pContainerBusca.setPreferredSize(new Dimension(350, 35));
        
        atualizarCampoBusca("Nome"); 
        
        JButton bBusca = criarBotao("Buscar", COR_AZUL_PRINCIPAL);
        bBusca.setPreferredSize(new Dimension(100, 35));

        topo.add(new JLabel("Filtrar por: ")); topo.add(comboFiltro); 
        topo.add(pContainerBusca); topo.add(bBusca);
        p.add(topo, BorderLayout.NORTH);

        // Configura as colunas da tabela
        String[] colunas = {"ID", "Nome", "CPF", "CRO", "Valor (R$)", "Especialidade", "ID_REAL"};
        modelo = new DefaultTableModel(colunas, 0) {
			private static final long serialVersionUID = 1L;
			// Impede a edição direta nas células
			public boolean isCellEditable(int r, int c) { return false; }
        };
        tabela = new JTable(modelo);
        estilizarTabela(tabela); 
        
        // Oculta a coluna que guarda o ID real
        tabela.getColumnModel().getColumn(6).setMinWidth(0); tabela.getColumnModel().getColumn(6).setMaxWidth(0);
        tabela.getColumnModel().getColumn(0).setPreferredWidth(50);
        
        // Adiciona Listener para editar ao dar dois cliques
        tabela.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) { if (e.getClickCount() == 2) editar(); }
        });
        
        p.add(new JScrollPane(tabela), BorderLayout.CENTER);

        // Painel de botões de Ação (Editar e Excluir)
        JPanel bot = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10)); 
        bot.setBackground(COR_CINZA_CLARO);
        
        JButton bEdit = criarBotao("Editar Selecionado", new Color(255, 165, 0)); 
        JButton bDel = criarBotao("Excluir Selecionado", new Color(200, 60, 60)); 
        
        bEdit.setPreferredSize(new Dimension(180, 45)); 
        bDel.setPreferredSize(new Dimension(180, 45)); 

        bot.add(bEdit); bot.add(bDel);
        p.add(bot, BorderLayout.SOUTH);
        
        // Configura as ações dos botões de busca, edição e exclusão
        bBusca.addActionListener(e -> pesquisar());
        bEdit.addActionListener(e -> editar());
        bDel.addActionListener(e -> excluir());
        // Configura a troca do campo de busca ao mudar o filtro
        comboFiltro.addActionListener(e -> atualizarCampoBusca((String)comboFiltro.getSelectedItem()));
        return p;
    }

    // --- MÉTODOS DE ESTILIZAÇÃO ---
    // Cria um campo de texto com estilo
    private JTextField criarCampoTexto() { 
        JTextField t = new JTextField(); 
        t.setFont(new Font("Segoe UI", Font.PLAIN, 15)); 
        t.setPreferredSize(new Dimension(0, 35)); 
        t.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(190, 190, 190)),
            new EmptyBorder(5, 10, 5, 10)
        ));
        return t; 
    }
    // Cria um botão estilizado
    private JButton criarBotao(String t, Color c) { 
        JButton b = new JButton(t); 
        b.setBackground(c); 
        b.setForeground(COR_BRANCO_FUNDO); 
        b.setFont(new Font("Segoe UI", Font.BOLD, 14)); 
        b.setFocusPainted(false); 
        b.setBorderPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b; 
    }
    // Aplica o estilo visual no JComboBox
    private void estilizarCombo(JComboBox<?> c) { 
        c.setBackground(COR_BRANCO_FUNDO); 
        c.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        c.setPreferredSize(new Dimension(100, 35));
    }
    // Aplica o estilo visual na JTable
    private void estilizarTabela(JTable t) { 
        t.setRowHeight(30); 
        t.setFont(new Font("Segoe UI", Font.PLAIN, 14)); 
        t.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14)); 
        t.getTableHeader().setBackground(new Color(220, 230, 250));
        t.setSelectionBackground(new Color(150, 190, 255));
        t.setGridColor(new Color(220, 220, 220));
    }
    
    // Configura o campo para aceitar apenas dígitos e limita o tamanho
    private void configurarCampoNumerico(JTextField campo, int limite) { 
        campo.addKeyListener(new KeyAdapter() { 
            public void keyTyped(KeyEvent e) { 
                if(!Character.isDigit(e.getKeyChar()) || campo.getText().length() >= limite) e.consume(); 
            }
        }); 
    }
    
    // Troca o campo de busca (tBusca) dinamicamente com ou sem máscara
    private void atualizarCampoBusca(String tipo) { 
        pContainerBusca.removeAll(); 
        if(tipo.equals("CPF")) { 
            try { tBusca = new JFormattedTextField(new MaskFormatter("###.###.###-##")); } catch(Exception e){} 
        } else if(tipo.equals("CRO")) { 
            tBusca = new JTextField(); 
            configurarCampoNumerico(tBusca, 6);
        } else { 
            tBusca = new JTextField(); 
        } 
        tBusca.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        tBusca.setPreferredSize(new Dimension(200, 35));
        pContainerBusca.add(tBusca); 
        pContainerBusca.revalidate(); 
        pContainerBusca.repaint();
    }
    
    // Função auxiliar para posicionar Label e Campo lado a lado no GridBagLayout
    private void adicionarCampoGrid(JPanel p, GridBagConstraints gbc, int linha, String label, JComponent campo) { 
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 15));
        
        gbc.gridy = linha; 
        gbc.gridwidth = 1; 
        
        // Posição da Label
        gbc.gridx = 0; 
        gbc.anchor = GridBagConstraints.EAST; 
        
        // Ajuste: Garante que o rótulo ocupe o máximo de espaço horizontal na coluna 0, forçando o alinhamento à direita.
        gbc.fill = GridBagConstraints.HORIZONTAL; 
        p.add(lbl, gbc); 
        
        // Posição do Campo
        gbc.gridx = 1; 
        gbc.anchor = GridBagConstraints.WEST; 
        gbc.fill = GridBagConstraints.HORIZONTAL; 
        p.add(campo, gbc); 
        
        // Volta o fill para o padrão após adicionar o rótulo
        gbc.fill = GridBagConstraints.HORIZONTAL;
    }

    // --- LÓGICA DE NEGÓCIO (CRUD) ---

    // Método principal: Salva um novo dentista ou altera o dentista atual
    private void salvarOuAlterar() {
        try {
            // 1. Validação se os campos obrigatórios estão preenchidos
            if (tNome.getText().trim().isEmpty() || 
                tCro.getText().trim().isEmpty() ||
                tValor.getText().trim().isEmpty() ||
                tEmail.getText().trim().isEmpty()) {
                
                JOptionPane.showMessageDialog(this, "Preencha todos os campos obrigatórios!", "Aviso", JOptionPane.WARNING_MESSAGE);
                return; 
            }
            
            // 2. Validação básica do CPF
            String cpfLimpo = tCpf.getText().replaceAll("[^0-9]", "");
            if(cpfLimpo.length() != 11) { JOptionPane.showMessageDialog(this, "CPF Inválido! Precisa de 11 dígitos.", "Erro", JOptionPane.ERROR_MESSAGE); return; }

            // 3. Monta o objeto Dentista com os dados do formulário
            Dentista d = new Dentista();
            d.setNome(tNome.getText()); 
            d.setCpf(tCpf.getText()); 
            d.setEmail(tEmail.getText());
            d.setCro(Integer.parseInt(tCro.getText())); 
            d.setValorConsulta(Double.parseDouble(tValor.getText().replace(",", ".")));
            d.setEspecialidade((Especialidade) comboEsp.getSelectedItem());

            // --- 3.5. VALIDAÇÃO DE DUPLICIDADE ---
            String novoCpf = d.getCpf();
            int novoCro = d.getCro();

            RepositorioDentista repo = new RepositorioDentista();
            List<Dentista> todosDentistas = repo.pesquisar("", "Nome");

            boolean cpfDuplicado = false;
            boolean croDuplicado = false;

            for (Dentista existente : todosDentistas) {
                // Ignora o registro atual se estiver em modo de edição
                if (dentistaAtual != null && existente.getId() == dentistaAtual.getId()) {
                    continue;
                }

                // Checa se o CPF ou o CRO são iguais aos de algum dentista existente
                if (existente.getCpf().equals(novoCpf)) {
                    cpfDuplicado = true;
                }
                if (existente.getCro() == novoCro) {
                    croDuplicado = true;
                }
            }

            String mensagemErro = "";
            // Monta a mensagem específica caso encontre duplicidade
            if (cpfDuplicado && croDuplicado) {
                mensagemErro = "❌ Erro: O CPF e o CRO informados já estão cadastrados em outro dentista. Por favor, verifique e altere ambos os campos.";
            } else if (cpfDuplicado) {
                mensagemErro = "❌ Erro: O CPF informado (" + novoCpf + ") já está cadastrado em outro dentista. Por favor, verifique e altere o campo CPF.";
            } else if (croDuplicado) {
                mensagemErro = "❌ Erro: O CRO informado (" + novoCro + ") já está cadastrado em outro dentista. Por favor, verifique e altere o campo CRO.";
            }

            // Se houver erro de duplicidade, exibe a mensagem e para
            if (!mensagemErro.isEmpty()) {
                JOptionPane.showMessageDialog(this, mensagemErro, "Duplicidade Encontrada", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // 4. Decisão: Chama o método salvar ou alterar
            if (dentistaAtual != null) {
                d.setId(dentistaAtual.getId());
                repo.alterar(d);
                JOptionPane.showMessageDialog(this, "✅ Dentista atualizado com sucesso!");
            } else {
                repo.salvar(d); 
                JOptionPane.showMessageDialog(this, "✅ Novo dentista salvo com sucesso!");
            }
            
            // Limpa os campos e atualiza a lista
            limpar(); 
            pesquisar();

        } catch(NumberFormatException ex) {
            // Captura erro se o usuário tentar salvar letras em campos que só aceitam números
            JOptionPane.showMessageDialog(this, "Erro de formato: O Valor e o CRO devem ser números válidos!", "Erro", JOptionPane.ERROR_MESSAGE);
        } catch(Exception ex) { 
            // Captura qualquer outro erro inesperado
            JOptionPane.showMessageDialog(this, "Erro ao processar a operação: " + ex.getMessage(), "Erro no Repositório", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Pega o dentista selecionado na tabela e carrega os dados para edição
    private void editar() {
        int row = tabela.getSelectedRow();
        if(row == -1) { JOptionPane.showMessageDialog(this, "Selecione uma linha para editar!"); return; }
        
        // Pega o ID real do dentista
        int id = (int) tabela.getValueAt(row, 6);
        List<Dentista> lista = new RepositorioDentista().pesquisar("", "Nome");
        Dentista d = lista.stream().filter(x -> x.getId() == id).findFirst().orElse(null);
        
        if(d != null) {
            dentistaAtual = d;
            // Preenche o formulário com os dados do dentista
            tNome.setText(d.getNome()); 
            tCpf.setText(d.getCpf()); 
            tCro.setText(String.valueOf(d.getCro()));
            tValor.setText(String.valueOf(d.getValorConsulta())); 
            tEmail.setText(d.getEmail());
            
            // Seleciona a especialidade correta no ComboBox
            for(int i=0; i<comboEsp.getItemCount(); i++) {
                if(comboEsp.getItemAt(i).getId() == d.getEspecialidade().getId()) {
                    comboEsp.setSelectedIndex(i); break;
                }
            }
            bSalvar.setText("ATUALIZAR"); // Altera o texto do botão
            abas.setSelectedIndex(0); // Volta para a aba de Cadastro
        }
    }

    // Limpa todos os campos do formulário e reseta o modo de edição
    private void limpar() { 
        tNome.setText(""); 
        tCpf.setText(""); 
        tCro.setText(""); 
        tValor.setText(""); 
        tEmail.setText(""); 
        // Reseta o objeto de edição e o texto do botão
        dentistaAtual = null; 
        bSalvar.setText("SALVAR / ATUALIZAR");
    }
    
    // Exclui o dentista selecionado na tabela, se o usuário confirmar
    private void excluir() {
        int row = tabela.getSelectedRow();
        // Verifica se há uma linha selecionada e pede confirmação
        if(row != -1 && JOptionPane.showConfirmDialog(this, "Tem certeza que deseja excluir o registro?", "Confirmação de Exclusão", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            // Pega o ID real e chama o método de exclusão
            int id = (int) tabela.getValueAt(row, 6);
            try { 
                new RepositorioDentista().excluir(id); 
                pesquisar(); // Recarrega a lista
            } catch(Exception e) {
                JOptionPane.showMessageDialog(this, "Erro ao excluir o dentista: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    // Busca a lista de dentistas no repositório (com ou sem filtro) e preenche a tabela
    private void pesquisar() {
        if (modelo == null) return;
        modelo.setRowCount(0); // Limpa as linhas anteriores
        
        String tipo = (String) comboFiltro.getSelectedItem();
        String termo = (tBusca != null) ? tBusca.getText() : "";
        
        // Chama o método de pesquisa do repositório
        List<Dentista> lista = new RepositorioDentista().pesquisar(termo, tipo);
        
        if(lista != null) {
            // Adiciona cada dentista retornado como uma nova linha na tabela
            for (Dentista d : lista) {
                modelo.addRow(new Object[]{
                    d.getId(), 
                    d.getNome(), 
                    d.getCpf(), 
                    d.getCro(), 
                    d.getValorConsulta(), 
                    d.getEspecialidade(), 
                    // ID real é guardado na última coluna oculta
                    d.getId() 
                });
            }
        }
    }

	public Color getCOR_BRANCO() {
		return COR_BRANCO_FUNDO;
	}
}