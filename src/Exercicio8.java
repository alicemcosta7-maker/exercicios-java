public class Exercicio8 {
    public static int contarPorAutor(Livro[] livros, String autor) {
        int contador = 0;

        for (int i = 0; i < livros.length; i++) {
            if (livros[i].autor.equals(autor)) {
                contador++;
            }
        }

        return contador;
    }

    public static void main(String[] args) {

        Livro[] livros = {
            new Livro("O amor não é óbvio", 89.90),
            new Livro("Coisas óbvias sobre o amor", 120.00),
            new Livro("A jogada do amor", 75.50),
            new Livro("Os sete maridos de evelyn hugo", 99.90),
            new Livro("Inimigo público número 2", 101.90)

        };

        System.out.println("O amor não é óbvio:"
          + contarPorAutor(livros, "O amor não é óbvio")
          + "livro(s)");

        System.out.println("Elaie Baeta:"
            + contarPorAutor(livros, "Elaine Baeta")
            + "livro(s)");
    }
    
}
