package entities;

public class Gestor extends Pessoa {
    private int id;
    private String email;

    public Gestor(String name, int age, int id, String email, String role) {
        super(name, age, role);
        this.email = email;
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
