public class Matricula {
    private Aluno aluno;
    private Curso curso;
    private Pagamento pagamento;

    public Matricula(Aluno aluno, Curso curso, Pagamento pagamento) {
        this.aluno = aluno;
        this.curso = curso;
        this.pagamento = pagamento;
    }

    public void realizarMatricula(){

        curso.adicionarAluno(aluno);

        System.out.println(" Nome: " + aluno.getNome() + " Curso: " + curso.getNomeCurso());
        pagamento.processarPagamento();
        System.out.println("Pagamento realizado com sucesso!! ");


    }



    public Aluno getAluno() {
        return aluno;
    }

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    public Pagamento getPagamento() {
        return pagamento;
    }

    public void setPagamento(Pagamento pagamento) {
        this.pagamento = pagamento;
    }
}
