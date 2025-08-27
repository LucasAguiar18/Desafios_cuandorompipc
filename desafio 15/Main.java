public class Main {
    public static void main(String[] args) {
        Vehiculo[] competidores = new Vehiculo[4];

        competidores[0] = new Auto("Auto Rojo");
        competidores[1] = new Moto("Moto Azul");
        competidores[2] = new Auto("Auto Verde");
        competidores[3] = new Moto("Moto Negra");

        Carrera carrera = new Carrera(competidores);
        carrera.iniciarCarrera();
    }
}
