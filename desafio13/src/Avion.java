public class Avion extends VehiculoAereo {

    public Avion(int id) {
        super(id);
    }

    @Override
    public void despegar() {
        System.out.println("El avión #" + id + " ha despegado.");
    }
}
