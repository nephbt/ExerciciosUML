package atv3;

public class Esfera {
    private double raio;


    public Esfera(double raio) {
        this.raio = raio;
    }

    public void calcularArea(){
        double areaTotal;
        double volume;

        if (raio < 0){
            System.out.println("O raio não pode ser negativo!");
        } else {
            areaTotal = (4 * 3.1415 * (raio * raio));
            volume = ((4/3) * 3.1415 * (raio * raio * raio));
            System.out.println("Area total =  " +  areaTotal + "cm²");
            System.out.println("Volume =  " + volume + "cm³");
        }
    }
}
