package atv11;

public class MainFuncionario {
    public static void main(String[] args) {
        Funcionario funcionario = new Funcionario("Bruno", 1500, 0);

        System.out.println("Salario Aumento: " + funcionario.calcularAumento(30));
        System.out.println("INSS: " + funcionario.calcularINSS());
        System.out.println("Imposto de Renda: " + funcionario.calcularImpostoRenda());
        System.out.println("Valor do IRPF: " + funcionario.calcularValorIRPF(funcionario.calcularImpostoRenda()));

    }
}
