public class Cliente {
    private String Nome;
   private String Email;
   private int id;

    public Cliente(String Nome, String Email, int id) {
        Nome = Nome;
        Email = Email;
        id = id;

    }

    public String getNome() {
        return Nome;
    }

    public void setNome(String nome) {
        Nome = nome;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}

