import java.util.Scanner;

public class SistemaBiblioteca {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Biblioteca minhaBiblioteca = new Biblioteca();
        Autor autor1 = new Autor(1, "Fernando Noronha");
        Autor autor2 = new Autor(1, "Joao Frango");
        minhaBiblioteca.cadastrarAutor(new Autor(3, "Richard Neves"));
        minhaBiblioteca.cadastrarLivro(new Livro(101, "Cartas de amor", autor1 ));
        minhaBiblioteca.cadastrarLivro(new Livro(102, "Cartas de um amor morto", autor2 ));

        System.out.println("=== Bem vindo ao sistema de livros disponiveis para emprestimo ===");
        boolean executando = true;
        while(executando) {
            System.out.println("\nDeseja ver os livros disponiveis? (SIM/NAO) ");
            String resposta = scanner.nextLine();

            if(resposta.equals("SIM")){
                System.out.println("\n--- LIVROS DISPONIVEIS ---");
                boolean temLivroDisponivel = false;

                for (Livro l : minhaBiblioteca.getLivros()) {
                    if (l.disponibilidade){
                        System.out.println(l.toString());
                        temLivroDisponivel = true;
                    }
                }
                if(!temLivroDisponivel){
                    System.out.println("Todos os nossos livros foram emprestados, volte outro dia!");
                    break;
                }

                System.out.println("\nDigite o ID do livro que deseja pegar emprestado:");
                int idEscolhido = Integer.parseInt(scanner.nextLine());
                Livro livroSelecionado = null;
                for(Livro l : minhaBiblioteca.getLivros()){
                    if(l.id == idEscolhido && l.disponibilidade){
                        livroSelecionado = l;
                    }
                }


            if(livroSelecionado != null){
                System.out.println("Digite seu nome para o contrato de locacao");
                String nomeCliente = scanner.nextLine();

                Emprestimo novoEmprestimo = new Emprestimo(minhaBiblioteca.getEmprestimos().size() + 1, livroSelecionado, nomeCliente);
                minhaBiblioteca.getEmprestimos().add(novoEmprestimo);

                livroSelecionado.disponibilidade = false;
                System.out.println("Sucesso! O livro " + livroSelecionado.titulo + "foi reservado para " + nomeCliente);

                System.out.println("A biblioteca agradece, deseja encerrar seu atendimento? (SIM/NAO)");
                String repostaFinalCliente = scanner.nextLine();

                if (repostaFinalCliente.equals("SIM")) {
                    executando = true;
                }
                else {
                    System.out.println("Volte sempre!");
                }
            }else {
                System.out.println("ID invalido ou livro indisponivel. Tente novamente.");
            }


            } else if (resposta.equals("NAO")) {
                System.out.println("Ok ate logo");
                executando = false;

            }else {
                System.out.println("Opcao invalida. Digite SIM ou NAO");
            }

        }
        scanner.close();
    }
}
