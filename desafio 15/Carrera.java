public class Carrera {
    private Vehiculo[] competidores;

    public Carrera(Vehiculo[] competidores) {
        this.competidores = competidores;
    }

    public void iniciarCarrera() {
        System.out.println("¡Comienza la carrera!\n");

        for (int ronda = 1; ronda <= 5; ronda++) {
            System.out.println("Ronda " + ronda + ":");
            for (Vehiculo v : competidores) {
                v.avanzar();
            }
            System.out.println();
        }

        determinarGanador();
    }

    private void determinarGanador() {
        Vehiculo ganador = competidores[0];

        for (Vehiculo v : competidores) {
            if (v.getDistanciaRecorrida() > ganador.getDistanciaRecorrida()) {
                ganador = v;
            }
        }

        System.out.println("¡El ganador es " + ganador.getNombre() + " con " + ganador.getDistanciaRecorrida() + " metros!");
    }
}
