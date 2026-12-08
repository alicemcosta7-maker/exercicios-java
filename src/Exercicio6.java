public class Exercicio6 {

    public static void main(String[] args) {

        Aluno[] alunos = {
            new Aluno("Luiz", 8.5),
            new Aluno("Patricia", 5.5),
            new Aluno("Severino", 7.25),
            new Aluno("Jackson", 9.0)
        };

        int posicao = buscarPorNome(alunos, "Severino");

        if (posicao != -1) {
            System.out.println(alunos[posicao].nome +
                "| média:" + alunos[posicao].media);
        }

        int posicao2 = buscarPorNome(alunos, "Fernanda");

        if (posicao2 == -1){
            System.out.println("Fernanda: aluno não encontrado.");
        }
    }
    
}
