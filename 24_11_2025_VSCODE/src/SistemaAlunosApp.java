import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SistemaAlunosApp extends JFrame {
    private ListaEncadeada listaAlunos;
    
    // Componentes da interface
    private JTextField txtMatricula, txtNome, txtNota, txtPosicao, txtBuscarMatricula;
    private JTextArea txtListaAlunos;
    private JLabel lblContador;
    private JButton btnAdicionarInicio, btnAdicionarFim, btnAdicionarPosicao;
    private JButton btnRemoverInicio, btnRemoverFim, btnRemoverPosicao, btnRemoverMatricula;
    private JButton btnBuscar, btnOrdenarNome, btnOrdenarNota, btnLimpar;
    
    public SistemaAlunosApp() {
        listaAlunos = new ListaEncadeada();
        inicializarComponentes();
        configurarInterface();
        adicionarAlunosExemplo();
        atualizarLista();
    }
    
    private void adicionarAlunosExemplo() {
        // Adicionar exemplos diretamente na lista para teste
        listaAlunos.adicionarFim("2023001", "Ana Silva", 8.5);
        listaAlunos.adicionarFim("2023002", "Carlos Oliveira", 7.2);
        listaAlunos.adicionarFim("2023003", "Maria Santos", 9.1);
    }
    
    private void inicializarComponentes() {
        // Campos de entrada com tamanhos ajustados
        txtMatricula = new JTextField(12);
        txtNome = new JTextField(15);
        txtNota = new JTextField(8);
        txtPosicao = new JTextField(5);
        txtBuscarMatricula = new JTextField(12);
        
        // Área de texto para lista
        txtListaAlunos = new JTextArea(20, 60);
        txtListaAlunos.setEditable(false);
        txtListaAlunos.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(txtListaAlunos);
        
        // Labels
        lblContador = new JLabel("Total de alunos: 0");
        lblContador.setFont(new Font("Arial", Font.BOLD, 12));
        
        // Botões com tamanhos consistentes
        btnAdicionarInicio = new JButton("Adicionar Início");
        btnAdicionarFim = new JButton("Adicionar Fim");
        btnAdicionarPosicao = new JButton("Adicionar Posição");
        
        btnRemoverInicio = new JButton("Remover Início");
        btnRemoverFim = new JButton("Remover Fim");
        btnRemoverPosicao = new JButton("Remover Posição");
        btnRemoverMatricula = new JButton("Remover Matrícula");
        
        btnBuscar = new JButton("Buscar");
        btnOrdenarNome = new JButton("Ordenar por Nome");
        btnOrdenarNota = new JButton("Ordenar por Nota");
        btnLimpar = new JButton("Limpar Campos");
        
        // Adicionar listeners
        adicionarListeners();
    }
    
    private void adicionarListeners() {
        btnAdicionarInicio.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                adicionarInicio();
            }
        });
        
        btnAdicionarFim.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                adicionarFim();
            }
        });
        
        btnAdicionarPosicao.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                adicionarPosicao();
            }
        });
        
        btnRemoverInicio.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                removerInicio();
            }
        });
        
        btnRemoverFim.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                removerFim();
            }
        });
        
        btnRemoverPosicao.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                removerPosicao();
            }
        });
        
        btnRemoverMatricula.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                removerPorMatricula();
            }
        });
        
        btnBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarAluno();
            }
        });
        
        btnOrdenarNome.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ordenarPorNome();
            }
        });
        
        btnOrdenarNota.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ordenarPorNota();
            }
        });
        
        btnLimpar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                limparCampos();
            }
        });
    }
    
    private void configurarInterface() {
        setTitle("Sistema de Alunos - Lista Encadeada");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(15, 15));
        
        // Painel principal com padding
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // ========== PAINEL SUPERIOR - CADASTRO ==========
        JPanel painelCadastro = new JPanel(new GridBagLayout());
        painelCadastro.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(), "Cadastro de Aluno", 
            TitledBorder.LEFT, TitledBorder.TOP));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Linha 1 - Matrícula e Nome
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.EAST;
        painelCadastro.add(new JLabel("Matrícula:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        painelCadastro.add(txtMatricula, gbc);
        
        gbc.gridx = 2; gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.EAST;
        painelCadastro.add(new JLabel("Nome:"), gbc);
        
        gbc.gridx = 3; gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridwidth = 2;
        painelCadastro.add(txtNome, gbc);
        
        // Linha 2 - Nota e Posição
        gbc.gridx = 0; gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.gridwidth = 1;
        painelCadastro.add(new JLabel("Nota:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.WEST;
        painelCadastro.add(txtNota, gbc);
        
        gbc.gridx = 2; gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.EAST;
        painelCadastro.add(new JLabel("Posição:"), gbc);
        
        gbc.gridx = 3; gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.WEST;
        painelCadastro.add(txtPosicao, gbc);
        
        // ========== PAINEL DE BOTÕES DE ADIÇÃO ==========
        JPanel painelBotoesAdicao = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        painelBotoesAdicao.setBorder(BorderFactory.createEmptyBorder(10, 0, 5, 0));
        
        painelBotoesAdicao.add(btnAdicionarInicio);
        painelBotoesAdicao.add(btnAdicionarFim);
        painelBotoesAdicao.add(btnAdicionarPosicao);
        painelBotoesAdicao.add(Box.createHorizontalStrut(20)); // Espaçador
        painelBotoesAdicao.add(btnLimpar);
        
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.gridwidth = 5;
        gbc.anchor = GridBagConstraints.CENTER;
        painelCadastro.add(painelBotoesAdicao, gbc);
        
        // ========== PAINEL CENTRAL - OPERAÇÕES ==========
        JPanel painelCentral = new JPanel(new GridLayout(2, 1, 15, 15));
        
        // Sub-painel de remoção
        JPanel painelRemocao = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        painelRemocao.setBorder(BorderFactory.createTitledBorder("Operações de Remoção"));
        
        painelRemocao.add(btnRemoverInicio);
        painelRemocao.add(btnRemoverFim);
        painelRemocao.add(btnRemoverPosicao);
        painelRemocao.add(btnRemoverMatricula);
        
        // Sub-painel de busca e ordenação
        JPanel painelBuscaOrdenacao = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        painelBuscaOrdenacao.setBorder(BorderFactory.createTitledBorder("Busca e Ordenação"));
        
        painelBuscaOrdenacao.add(new JLabel("Buscar Matrícula:"));
        painelBuscaOrdenacao.add(txtBuscarMatricula);
        painelBuscaOrdenacao.add(btnBuscar);
        painelBuscaOrdenacao.add(Box.createHorizontalStrut(20)); // Espaçador
        painelBuscaOrdenacao.add(btnOrdenarNome);
        painelBuscaOrdenacao.add(btnOrdenarNota);
        
        painelCentral.add(painelRemocao);
        painelCentral.add(painelBuscaOrdenacao);
        
        // ========== PAINEL INFERIOR - LISTA ==========
        JPanel painelLista = new JPanel(new BorderLayout(10, 10));
        painelLista.setBorder(BorderFactory.createTitledBorder("Lista de Alunos - Lista Encadeada"));
        
        // Cabeçalho da lista
        JPanel painelCabecalho = new JPanel(new BorderLayout());
        JLabel lblTituloLista = new JLabel("Posição | Matrícula | Nome | Nota");
        lblTituloLista.setFont(new Font("Monospaced", Font.BOLD, 12));
        lblTituloLista.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 0));
        painelCabecalho.add(lblTituloLista, BorderLayout.WEST);
        painelCabecalho.add(lblContador, BorderLayout.EAST);
        painelCabecalho.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.GRAY));
        
        painelLista.add(painelCabecalho, BorderLayout.NORTH);
        painelLista.add(new JScrollPane(txtListaAlunos), BorderLayout.CENTER);
        
        // ========== MONTAGEM FINAL ==========
        mainPanel.add(painelCadastro, BorderLayout.NORTH);
        mainPanel.add(painelCentral, BorderLayout.CENTER);
        mainPanel.add(painelLista, BorderLayout.SOUTH);
        
        add(mainPanel, BorderLayout.CENTER);
        
        // Configuração final da janela
        pack();
        setLocationRelativeTo(null); // Centralizar na tela
        setMinimumSize(new Dimension(900, 700));
    }
    
    // Métodos de ação CORRIGIDOS
    private void adicionarInicio() {
        System.out.println("Botão Adicionar Início clicado!"); // Debug
        
        String matricula = txtMatricula.getText().trim();
        String nome = txtNome.getText().trim();
        String notaText = txtNota.getText().trim();
        
        System.out.println("Dados: " + matricula + ", " + nome + ", " + notaText); // Debug
        
        if (matricula.isEmpty() || nome.isEmpty() || notaText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos!", "Atenção", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            double nota = Double.parseDouble(notaText);
            
            // Verificar se a matrícula já existe
            if (listaAlunos.buscarPorMatricula(matricula) != null) {
                JOptionPane.showMessageDialog(this, "Matrícula já existe!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Adicionar na lista
            boolean sucesso = listaAlunos.adicionarInicio(matricula, nome, nota);
            System.out.println("Adição no início: " + sucesso); // Debug
            
            if (sucesso) {
                atualizarLista();
                limparCampos();
                JOptionPane.showMessageDialog(this, "Aluno adicionado no início!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao adicionar aluno!", "Erro", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Nota deve ser um número válido!\nExemplo: 8.5 ou 7", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void adicionarFim() {
        System.out.println("Botão Adicionar Fim clicado!"); // Debug
        
        String matricula = txtMatricula.getText().trim();
        String nome = txtNome.getText().trim();
        String notaText = txtNota.getText().trim();
        
        if (matricula.isEmpty() || nome.isEmpty() || notaText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos!", "Atenção", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            double nota = Double.parseDouble(notaText);
            
            if (listaAlunos.buscarPorMatricula(matricula) != null) {
                JOptionPane.showMessageDialog(this, "Matrícula já existe!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            boolean sucesso = listaAlunos.adicionarFim(matricula, nome, nota);
            System.out.println("Adição no fim: " + sucesso); // Debug
            
            if (sucesso) {
                atualizarLista();
                limparCampos();
                JOptionPane.showMessageDialog(this, "Aluno adicionado no fim!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            }
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Nota deve ser um número válido!\nExemplo: 8.5 ou 7", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void adicionarPosicao() {
        System.out.println("Botão Adicionar Posição clicado!"); // Debug
        
        String matricula = txtMatricula.getText().trim();
        String nome = txtNome.getText().trim();
        String notaText = txtNota.getText().trim();
        String posicaoText = txtPosicao.getText().trim();
        
        if (matricula.isEmpty() || nome.isEmpty() || notaText.isEmpty() || posicaoText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos!", "Atenção", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            double nota = Double.parseDouble(notaText);
            int posicao = Integer.parseInt(posicaoText);
            
            if (listaAlunos.buscarPorMatricula(matricula) != null) {
                JOptionPane.showMessageDialog(this, "Matrícula já existe!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            boolean sucesso = listaAlunos.adicionarPosicao(matricula, nome, nota, posicao);
            System.out.println("Adição na posição " + posicao + ": " + sucesso); // Debug
            
            if (sucesso) {
                atualizarLista();
                limparCampos();
                JOptionPane.showMessageDialog(this, "Aluno adicionado na posição " + posicao + "!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Posição inválida!\nA posição deve estar entre 0 e " + listaAlunos.contarElementos(), 
                    "Erro", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, 
                "Nota e posição devem ser números válidos!\nExemplo: Nota: 8.5, Posição: 2", 
                "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void removerInicio() {
        Aluno removido = listaAlunos.removerInicio();
        if (removido != null) {
            atualizarLista();
            JOptionPane.showMessageDialog(this, "Aluno removido: " + removido, "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Lista vazia!", "Atenção", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void removerFim() {
        Aluno removido = listaAlunos.removerFim();
        if (removido != null) {
            atualizarLista();
            JOptionPane.showMessageDialog(this, "Aluno removido: " + removido, "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Lista vazia!", "Atenção", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void removerPosicao() {
        try {
            String posicaoText = txtPosicao.getText().trim();
            if (posicaoText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Digite uma posição!", "Atenção", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            int posicao = Integer.parseInt(posicaoText);
            Aluno removido = listaAlunos.removerPosicao(posicao);
            
            if (removido != null) {
                atualizarLista();
                txtPosicao.setText("");
                JOptionPane.showMessageDialog(this, "Aluno removido: " + removido, "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Posição inválida!\nA posição deve estar entre 0 e " + (listaAlunos.contarElementos() - 1), 
                    "Erro", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Posição deve ser um número válido!", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void removerPorMatricula() {
        String matricula = txtBuscarMatricula.getText().trim();
        if (!matricula.isEmpty()) {
            Aluno removido = listaAlunos.removerPorMatricula(matricula);
            
            if (removido != null) {
                atualizarLista();
                txtBuscarMatricula.setText("");
                JOptionPane.showMessageDialog(this, "Aluno removido: " + removido, "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Matrícula não encontrada!", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Digite uma matrícula!", "Atenção", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void buscarAluno() {
        String matricula = txtBuscarMatricula.getText().trim();
        if (!matricula.isEmpty()) {
            Aluno aluno = listaAlunos.buscarPorMatricula(matricula);
            int posicao = listaAlunos.buscarPosicaoPorMatricula(matricula);
            
            if (aluno != null) {
                JOptionPane.showMessageDialog(this, 
                    "Aluno encontrado na posição " + posicao + ":\n" + aluno, 
                    "Resultado da Busca", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Matrícula não encontrada!", "Resultado da Busca", JOptionPane.WARNING_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Digite uma matrícula!", "Atenção", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void ordenarPorNome() {
        listaAlunos.ordenarPorNome();
        atualizarLista();
        JOptionPane.showMessageDialog(this, "Lista ordenada por nome!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void ordenarPorNota() {
        listaAlunos.ordenarPorNota();
        atualizarLista();
        JOptionPane.showMessageDialog(this, "Lista ordenada por nota!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void limparCampos() {
        txtMatricula.setText("");
        txtNome.setText("");
        txtNota.setText("");
        txtPosicao.setText("");
        txtMatricula.requestFocus(); // Colocar foco no primeiro campo
    }
    
    private void atualizarLista() {
        txtListaAlunos.setText("");
        String[] alunos = listaAlunos.listarAlunos();
        
        if (alunos.length == 0) {
            txtListaAlunos.setText("Lista vazia - Não há alunos cadastrados.");
        } else {
            for (int i = 0; i < alunos.length; i++) {
                txtListaAlunos.append(String.format("%-8d %s\n", i, alunos[i]));
            }
        }
        
        lblContador.setText("Total de alunos: " + listaAlunos.contarElementos());
        
        // Debug: mostrar conteúdo da lista no console
        System.out.println("Lista atualizada. Total: " + listaAlunos.contarElementos());
        for (String aluno : alunos) {
            System.out.println("  " + aluno);
        }
    }
    
    public static void main(String[] args) {
        try {
            // Usar o look and feel do sistema para melhor aparência
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new SistemaAlunosApp().setVisible(true);
            }
        });
    }
}