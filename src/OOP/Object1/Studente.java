package OOP.Object1;

public class Studente {
    private int id;
    private String nome;
    private String cognome;

    public Studente(int id, String nome, String cognome) {
        this.id = id;
        this.nome = nome;
        this.cognome = cognome;
    }

    public int getId() {
        return id;
    }

    public String getNome(){
        return nome;
    }

    public String getCognome(){
        return cognome;
    }

    public void setId(){
        this.id = id;
    }

    public void setNome(){
        this.nome = nome;
    }

    public void setCognome(){
        this.cognome = cognome;
    }

    @Override
    public String toString() {
        return "Studente{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", cognome='" + cognome + '\'' +
                '}';
    }
}
