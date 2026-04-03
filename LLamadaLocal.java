public class LLamadaLocal extends LLamada {
    private double precio;

    public LLamadaLocal(String numOrigen, String numDestino, int duracion) {
        super(numOrigen, numDestino, duracion);
        this.precio = 0.15;
    }

    @Override
    public double calcularPrecio() {
        return getDuracion() * precio;
    }

    @Override
    public String toString() {
        return "LLamadaLocal [Origen: " + getNumOrigen() +
               ", Destino: " + getNumDestino() +
               ", Duración: " + getDuracion() + "s" +
               ", Precio: " + String.format("%.2f", calcularPrecio()) + "€]";
    }
}
