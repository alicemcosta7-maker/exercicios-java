public class Funcionario {

    String nome;
    double salario;

    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    public boolean aplicarAumento(double percentual) {

        if (percentual <= 0 || percentual > 20) {
            return false;
        }

        salario = salario + (salario * percentual / 100);

        return true;
    }
    
}
