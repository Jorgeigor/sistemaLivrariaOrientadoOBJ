import java.time.LocalDateTime;

public class Emprestimo {
    Integer id;
    Livro livro;
    String nomeCLiente;
    LocalDateTime dataEmprestimo;
    LocalDateTime dataDevolucao;

    public Emprestimo(Integer id, Livro livro, String nomeCLiente){
        this.id = id;
        this.livro = livro;
        this.nomeCLiente = nomeCLiente;
        this.dataEmprestimo = LocalDateTime.now();
        this.dataDevolucao = null;
    }
}
