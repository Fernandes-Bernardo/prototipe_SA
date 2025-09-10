package entities;

public class Aluno extends Pessoa {
    private String ra;
    private String email;
    private String reclamacao;

    public Aluno(String name, int age, String ra, String email, String role) {
        super(name, age, role);
        this.ra = ra;
        this.email = email;
    }

    public Aluno(String name, int age, String ra, String email, String reclamacao, String role) {
        super(name, age, role);
        this.ra = ra;
        this.email = email;
        this.reclamacao = reclamacao;
    }

    public String getRa() {
        return ra;
    }

    public void setRa(String ra) {
        this.ra = ra;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getReclamacao() {
        return reclamacao;
    }

    public void setReclamacao(String reclamacao) {
        this.reclamacao = reclamacao;
    }
}
