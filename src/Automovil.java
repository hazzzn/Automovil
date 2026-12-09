public class Automovil {
    public static final int ANIO_PRIMER_AUTOMOVIL = 1886;

    private String marca;
    private String modelo;
    private int anio;

    public Automovil(String marca, String modelo, int anio) {
        setMarca(marca);
        setModelo(modelo);
        setAnio(anio);
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if (marca == null || marca.trim().isEmpty()) {
            throw new IllegalArgumentException("La marca no puede ser nula ni estar vacía.");
        }
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        if (modelo == null || modelo.trim().isEmpty()) {
            throw new IllegalArgumentException("El modelo no puede ser nulo ni estar vacío.");
        }
        this.modelo = modelo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        if (anio < ANIO_PRIMER_AUTOMOVIL) {
            throw new IllegalArgumentException("El año no puede ser menor que " + ANIO_PRIMER_AUTOMOVIL + ".");
        }
        this.anio = anio;
    }

    public void mostrarInformacion() {
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
        return "Automóvil: " + marca + " " + modelo + " (" + anio + ")";
    }
}
