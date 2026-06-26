//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Aluno a1= new Aluno("Fernando" , 1234,"44039539800");
        Aluno a2= new Aluno("Taluma" , 123478,"44039539887");
        Curso curso1 = new Curso("ads", 60);
        Curso curso2 = new Curso("manicure", 120);
        Professor p1 = new Professor("joao","tecnologia da infomaçao");

        Sistema sistema = new Sistema();
        //PAGAMENTOS DISPONIVEIS
        Pagamento pix = new Pix();
        Pagamento cartao = new Cartao();
        Pagamento boleto = new Boleto();
        Matricula matricula = new Matricula(a1,curso1,pix);

        //LISTAS DE CURSOS
        sistema.adicionarCurso(curso1);
        sistema.adicionarCurso(curso2);
        //LISTAS DE PROFESSORES
        sistema.adicionarProfessor(p1);
        //LISTA DE ALUNOS
        sistema.adicionarAluno(a1);
        sistema.adicionarAluno(a2);


        matricula.realizarMatricula();




    }
}