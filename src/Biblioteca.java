import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Livro> livros = new ArrayList<>();
    private List<Autor> autores = new ArrayList<>();
    private List<Emprestimo> emprestimos = new ArrayList<>();

    public void cadastrarLivro(Livro l){
        livros.add(l);
    }

    public void cadastrarAutor(Autor a){
        autores.add(a);
    }

    public void registrarEmprestimo(Emprestimo e){
        emprestimos.add(e);
    }

    public List<Livro> getLivros(){
        return livros;
    }

    public List<Autor> getAutores(){
        return autores;
    }

    public List<Emprestimo> getEmprestimos(){
        return emprestimos;
    }
}
