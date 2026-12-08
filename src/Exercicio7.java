public class Exercicio7 {
   
    public static void main(String[] args) {

        Funcionario[] funcionarios = {
            new Funcionario("Ricardo", 2500.00),
            new Funcionario("Tereza", 3200.00),
            new Funcionario("Josué", 4100.00),
            new Funcionario("Marlene", 1800.00)
        };

        boolean resultado = funcionarios[0].aplicarAumento(40);

        if (!resultado) {
            System.out.println("Percentual inválido.");
        }

        for (int i = 0; i < funcionarios.length; i++) {

            double salarioAnterior = funcionarios[i].salario;

            funcionarios[i].aplicarAumento(10);

            System.out.println(funcionarios[i].nome + "| R$ "
                + salarioAnterior + " para R$ "
                + funcionarios [i].salario);
        }
    }
}
