public class Exercicio5 {

    public static void main(String[] args) {

        Livro[] livros = {
            new Livro("O amor não é óbvio", 200.00),
            new Livro("Coisas óbvias sobre o amor", 237.20),
            new Livro("A jogada do amor", 20.00),
            new Livro("Os sete maridos de evelyn hugo", 15.00),
            new Livro("Inimigo público número 2", 15.00)
        };

        int contador = 0;

        for (int i = 0; i < livros.length; i++) {
             
            if (livros[i].preco > 50.00) {
                contador++;
            }
        }

    }
    
}
