import java.util.ArrayList;
public class Professor extends Pessoa{
    private String discipliina;




    public Professor(String nome,String discipliina) {
        setNome(nome);
        this.discipliina = discipliina;

    }

    public String getDiscipliina() {
        return discipliina;
    }

    public void setDiscipliina(String discipliina) {
        this.discipliina = discipliina;
    }

    @Override
    public String getNome() {
        return super.getNome();
    }
}
