public class Main {
    public static void main(String[] args) {
        VehiculoAereo[] vehiculos = new VehiculoAereo[3];

        // Crear vehículos con IDs únicos
        vehiculos[0] = new Avion(101);
        vehiculos[1] = new Helicoptero(202);
        vehiculos[2] = new Avion(102);

        // Mostrar el orden de despegue
        for (VehiculoAereo vehiculo : vehiculos) {
            vehiculo.despegar();
        }
    }
}
