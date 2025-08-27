public class Helicoptero extends VehiculoAereo {

    public Helicoptero(int id) {
        super(id);
    }

    @Override
    public void despegar() {
        System.out.println("El helicóptero #" + id + " ha despegado.");
    }
}
