public class Aluno extends Pessoa{
    private int matricula;
    private Aluno aluno;
    private Curso curso;



    public Aluno(String nome, int  matricula , String cpf) {
        setNome(nome);
        setCpf(cpf);
        this.matricula = matricula;
    }

    public void exibirAluno(){
    System.out.println("Nome " +  getNome() +  "  Cpf: " + getCpf() + " Matricula  " + getMatricula());
    System.out.println("-----------------------------");

    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }
}
