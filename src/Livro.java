import java.time.LocalDate;
import java.time.LocalDateTime;

public class Livro {
    Integer id;
    String titulo;
    Autor autor;
    Boolean disponibilidade;
    LocalDate dataCadastro;
    LocalDateTime dataAtualizacao;

    public Livro(int id, String titulo, Autor autor) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.disponibilidade = true;
        this.dataCadastro = LocalDate.now();
        this.dataAtualizacao = LocalDateTime.now();
    }

    @Override
    public String toString(){
        return id + " - " + titulo + " (" + autor + ")";
    }

}
