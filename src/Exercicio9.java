public class Exercicio9 {

    public static void main(String[] args) {

        ContaBancaria[] contas ={
            new ContaBancaria("Elise Zakaria", "001", "1001", 400.0),
            new ContaBancaria("Anya Butler", "001", "1002", 1200.0),
            new ContaBancaria("Sara Boustany", "001", "1003", 300.0),
            new ContaBancaria("Kristina Bogic", "001", "1004", 150.0)
        };

        for (int i = 0; i < contas.length; i++){
            if (contas[i].getSaldo() < 500.0) {
                contas[i].depositar(100.0);
            }
        }

        for (int i = 0; i < contas.length; i++) {
            System.out.println(contas[i].getTitular()
        }
    }
    
}
