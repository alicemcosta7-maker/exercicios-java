public class Exercicio3 {

    public static void main(String[] args) {

        Livro[] livros = {
            new Livro("O amor não é óbvio", 89.90),
            new Livro("Coisas óbvias sobre o amor", 120.00),
            new Livro("A jogada do amor", 75.50),
            new Livro("Os sete maridos de evelyn hugo", 99.90),
            new Livro("Inimigo público número 2", 101.90)
        };

        double total = 0;

        for (int i = 0; i < livros.length; i++) {
            total += livros[i].preco;
        }
        
        double media = total / livros.length;

        System.out.println("Total: R$ "+ total);
        System.out.println("Preço médio: R$ " + media);
    }
    
}
