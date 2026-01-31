import java.time.LocalDate;

public class Autor {
    Integer id;
    String nome;
    LocalDate dataNascimento;

    public Autor(int id, String nome) {
        this.id = id;
        this.nome = nome;
        this.dataNascimento = LocalDate.now();
    }

    @Override
    public String toString(){
        return nome;
    }
}
