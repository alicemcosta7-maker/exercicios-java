public class Exericio2 {
    public static void main(String[] args) {
        Aluno[] alunos = {
            new Aluno("Luiz", 8.5),
            new Aluno("Patricia", 5.5),
            new Aluno("Severino", 7.25),
            new Aluno("Jackson", 9.0)
        };

        System.out.println("Aprovados:");

        for (int i = 0; i< alunos.length; i++) {

            if (alunos[i].media >= 7.0) {
                System.out.println(alunos[i].nome);
            }
        }
    }
    
}
