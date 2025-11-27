
public class Aluno {
    private String matricula;
    private String nome;
    private double nota;
    private Aluno proximo;
    
    public Aluno(String matricula, String nome, double nota) {
        this.matricula = matricula;
        this.nome = nome;
        this.nota = nota;
        this.proximo = null;
    }
    
    // Getters e Setters
    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }
    
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    
    public double getNota() { return nota; }
    public void setNota(double nota) { this.nota = nota; }
    
    public Aluno getProximo() { return proximo; }
    public void setProximo(Aluno proximo) { this.proximo = proximo; }
    
    @Override
    public String toString() {
        return String.format("Matrícula: %s | Nome: %s | Nota: %.1f", matricula, nome, nota);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Aluno aluno = (Aluno) obj;
        return matricula.equals(aluno.matricula);
    }
}