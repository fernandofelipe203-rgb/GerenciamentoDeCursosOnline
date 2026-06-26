import java.util.ArrayList;


public class Sistema {
    private Aluno aluno;
    private Curso curso;

    ArrayList<Curso> cursos = new ArrayList<>();
    ArrayList<Aluno> alunos = new ArrayList<>();
    ArrayList<Professor> profesores = new ArrayList<>();

    public void cadastrarAluno(Aluno aluno , Curso curso){
        this.aluno = aluno;
        this.curso = curso;
        System.out.println("Aluno cadastrado com sucesso!!");
        System.out.println("Dados Cadastrados: \n " +getAluno().getNome() + " CPF: " + getAluno().getCpf() +  " Curso: " +getCurso().getNomeCurso());
        System.out.println("-------------------------------------------");
    }

    public void adicionarProfessor(Professor professor){
        profesores.add(professor);

    }
    public void listarProfessores(){
        System.out.println("===Professores cadastrados===");
        for(Professor professor: profesores){
            System.out.println(professor.getNome() + " Disciplina: " + professor.getDiscipliina());
        }
        System.out.println("----------------------");
    }

    public void adicionarAluno(Aluno aluno){
        alunos.add(aluno);

    }
    public void ListarAlunos(){
        System.out.println("===Alunos cadastrados===");
        for(Aluno aluno:alunos){
            aluno.exibirAluno();

        }
        System.out.println("----------------------");

    }
    public void adicionarCurso(Curso curso){
        cursos.add(curso);

    }
    public void listarCursos(){
        System.out.println("===Cursos cadastrados===");
        for(Curso curso:cursos){
            System.out.println("Nome do curso: " +curso.getNomeCurso() + " - Carga horaria: " + curso.getCargaHoraria());
        }
        System.out.println("----------------------");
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
}
