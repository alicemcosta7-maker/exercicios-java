public class Main {
    public static void main(String[] args) {
        Aluno[] alunos = {
            new Aluno("Luiz", 8.5),
            new Aluno("Patricia", 5.5),
            new Aluno("Severino", 7.5),
            new Aluno("Jackson", 9.0)
        };

        for (int i= 0; i< alunos.length; i++) {
            System.out.println(alunos[i].nome +
                " | média:" + alunos[i].media);
        }
    }
    
}
