package atv4;

public class Retangulo {
    private double comprimento;
    private double largura;

    public Retangulo(double comprimento, double largura) {
        this.comprimento = comprimento;
        this.largura = largura;
    }

    public void CalcularPerimetroEArea(){
        if (comprimento < 0 || largura < 0){
            System.out.println("Valores não pode ser negativos!");
        } else {
            double area = comprimento * largura;
            double perimetro = (largura * 4);
            System.out.println("Perimetro =  " + perimetro);
            System.out.println("Area =  " + area + "cm²");
        }

    }
}
