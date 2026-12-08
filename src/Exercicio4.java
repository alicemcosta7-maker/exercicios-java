public class Exercicio4 {

    public static void main(String[] args) {
        Livro[] livros = {
        };

        Livro maisCaro = livros[0];
        Livro maisBarato = livros[0];

        for (int i = 1; i < livros.length; i++) {

            if (livros[i].preco > maisCaro.preco) {
                maisCaro = livros[i];
            }

            if (livros[i].preco < maisBarato.preco) {
                maisBarato = livros[i];
            }
        }

        System.out.println("Livro mais caro:" + maisCaro.titulo
            + "| Preço: R$ " + maisCaro.preco);

        System.out.println("Livro mais barato:" + maisBarato.titulo
            + "| Preço: R$ " + maisBarato.preco);
    
    }
    
}
