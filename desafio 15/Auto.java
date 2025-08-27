import java.util.Random;

public class Auto extends Vehiculo {
    private Random random = new Random();

    public Auto(String nombre) {
        super(nombre);
    }

    @Override
    public void avanzar() {
        int avance = 10 + random.nextInt(11); // entre 10 y 20
        distanciaRecorrida += avance;
        System.out.println(nombre + " (Auto) avanzó " + avance + " metros.");
    }
}
