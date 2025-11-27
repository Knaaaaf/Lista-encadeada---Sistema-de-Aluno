
public class ListaEncadeada {
    private Aluno inicio;
    private int tamanho;
    
    public ListaEncadeada() {
        this.inicio = null;
        this.tamanho = 0;
    }
    
    // Adicionar no início
    public boolean adicionarInicio(String matricula, String nome, double nota) {
        Aluno novoAluno = new Aluno(matricula, nome, nota);
        novoAluno.setProximo(inicio);
        inicio = novoAluno;
        tamanho++;
        return true;
    }
    
    // Adicionar no fim
    public boolean adicionarFim(String matricula, String nome, double nota) {
        Aluno novoAluno = new Aluno(matricula, nome, nota);
        
        if (inicio == null) {
            inicio = novoAluno;
        } else {
            Aluno atual = inicio;
            while (atual.getProximo() != null) {
                atual = atual.getProximo();
            }
            atual.setProximo(novoAluno);
        }
        tamanho++;
        return true;
    }
    
    // Adicionar em posição específica
    public boolean adicionarPosicao(String matricula, String nome, double nota, int posicao) {
        if (posicao < 0 || posicao > tamanho) {
            return false;
        }
        
        if (posicao == 0) {
            return adicionarInicio(matricula, nome, nota);
        }
        
        if (posicao == tamanho) {
            return adicionarFim(matricula, nome, nota);
        }
        
        Aluno novoAluno = new Aluno(matricula, nome, nota);
        Aluno atual = inicio;
        
        for (int i = 0; i < posicao - 1; i++) {
            atual = atual.getProximo();
        }
        
        novoAluno.setProximo(atual.getProximo());
        atual.setProximo(novoAluno);
        tamanho++;
        return true;
    }
    
    // Remover do início
    public Aluno removerInicio() {
        if (inicio == null) {
            return null;
        }
        
        Aluno removido = inicio;
        inicio = inicio.getProximo();
        tamanho--;
        return removido;
    }
    
    // Remover do fim
    public Aluno removerFim() {
        if (inicio == null) {
            return null;
        }
        
        if (inicio.getProximo() == null) {
            Aluno removido = inicio;
            inicio = null;
            tamanho--;
            return removido;
        }
        
        Aluno atual = inicio;
        while (atual.getProximo().getProximo() != null) {
            atual = atual.getProximo();
        }
        
        Aluno removido = atual.getProximo();
        atual.setProximo(null);
        tamanho--;
        return removido;
    }
    
    // Remover por posição
    public Aluno removerPosicao(int posicao) {
        if (posicao < 0 || posicao >= tamanho) {
            return null;
        }
        
        if (posicao == 0) {
            return removerInicio();
        }
        
        Aluno atual = inicio;
        for (int i = 0; i < posicao - 1; i++) {
            atual = atual.getProximo();
        }
        
        Aluno removido = atual.getProximo();
        atual.setProximo(atual.getProximo().getProximo());
        tamanho--;
        return removido;
    }
    
    // Remover por matrícula
    public Aluno removerPorMatricula(String matricula) {
        if (inicio == null) {
            return null;
        }
        
        // Caso especial: remoção do início
        if (inicio.getMatricula().equals(matricula)) {
            return removerInicio();
        }
        
        Aluno atual = inicio;
        while (atual.getProximo() != null && !atual.getProximo().getMatricula().equals(matricula)) {
            atual = atual.getProximo();
        }
        
        if (atual.getProximo() == null) {
            return null; // Matrícula não encontrada
        }
        
        Aluno removido = atual.getProximo();
        atual.setProximo(atual.getProximo().getProximo());
        tamanho--;
        return removido;
    }
    
    // Buscar por matrícula
    public Aluno buscarPorMatricula(String matricula) {
        Aluno atual = inicio;
        
        while (atual != null) {
            if (atual.getMatricula().equals(matricula)) {
                return atual;
            }
            atual = atual.getProximo();
        }
        
        return null;
    }
    
    // Buscar por matrícula e retornar posição
    public int buscarPosicaoPorMatricula(String matricula) {
        Aluno atual = inicio;
        int posicao = 0;
        
        while (atual != null) {
            if (atual.getMatricula().equals(matricula)) {
                return posicao;
            }
            atual = atual.getProximo();
            posicao++;
        }
        
        return -1;
    }
    
    // Listar todos os alunos
    public String[] listarAlunos() {
        String[] alunos = new String[tamanho];
        Aluno atual = inicio;
        int index = 0;
        
        while (atual != null) {
            alunos[index++] = atual.toString();
            atual = atual.getProximo();
        }
        
        return alunos;
    }
    
    // Contar elementos
    public int contarElementos() {
        return tamanho;
    }
    
    // Ordenar por nome (Bubble Sort)
    public void ordenarPorNome() {
        if (tamanho < 2) {
            return;
        }
        
        boolean trocou;
        do {
            trocou = false;
            Aluno atual = inicio;
            
            while (atual.getProximo() != null) {
                if (atual.getNome().compareToIgnoreCase(atual.getProximo().getNome()) > 0) {
                    // Troca os dados dos nós
                    String tempMatricula = atual.getMatricula();
                    String tempNome = atual.getNome();
                    double tempNota = atual.getNota();
                    
                    atual.setMatricula(atual.getProximo().getMatricula());
                    atual.setNome(atual.getProximo().getNome());
                    atual.setNota(atual.getProximo().getNota());
                    
                    atual.getProximo().setMatricula(tempMatricula);
                    atual.getProximo().setNome(tempNome);
                    atual.getProximo().setNota(tempNota);
                    
                    trocou = true;
                }
                atual = atual.getProximo();
            }
        } while (trocou);
    }
    
    // Ordenar por nota (decrescente)
    public void ordenarPorNota() {
        if (tamanho < 2) {
            return;
        }
        
        boolean trocou;
        do {
            trocou = false;
            Aluno atual = inicio;
            
            while (atual.getProximo() != null) {
                if (atual.getNota() < atual.getProximo().getNota()) {
                    // Troca os dados dos nós
                    String tempMatricula = atual.getMatricula();
                    String tempNome = atual.getNome();
                    double tempNota = atual.getNota();
                    
                    atual.setMatricula(atual.getProximo().getMatricula());
                    atual.setNome(atual.getProximo().getNome());
                    atual.setNota(atual.getProximo().getNota());
                    
                    atual.getProximo().setMatricula(tempMatricula);
                    atual.getProximo().setNome(tempNome);
                    atual.getProximo().setNota(tempNota);
                    
                    trocou = true;
                }
                atual = atual.getProximo();
            }
        } while (trocou);
    }
    
    // Verificar se está vazia
    public boolean estaVazia() {
        return inicio == null;
    }
}
