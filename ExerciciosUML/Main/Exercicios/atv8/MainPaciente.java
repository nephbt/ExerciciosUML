package atv8;

public class MainPaciente {
    public static void main(String[] args) {
        Paciente paciente = new Paciente("Bruno", 62, 1.75);

        System.out.println("IMC: " + paciente.CalcularIMC());
        paciente.CalcularFaixaPeso(paciente.CalcularIMC());
    }
}
