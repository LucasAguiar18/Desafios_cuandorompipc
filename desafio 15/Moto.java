import java.util.Random;

public class Moto extends Vehiculo {
    private Random random = new Random();

    public Moto(String nombre) {
        super(nombre);
    }

    @Override
    public void avanzar() {
        int avance = 5 + random.nextInt(16); // entre 5 y 20
        distanciaRecorrida += avance;
        System.out.println(nombre + " (Moto) avanzó " + avance + " metros.");
    }
}
