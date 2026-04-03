public class LLamadaProvincial extends LLamada {
    private double precio1;
    private double precio2;
    private double precio3;
    private int franja;

    public LLamadaProvincial(String numOrigen, String numDestino, int duracion, int franja) {
        super(numOrigen, numDestino, duracion);
        this.precio1 = 0.20;
        this.precio2 = 0.25;
        this.precio3 = 0.30;
        this.franja = franja;
    }

    @Override
    public double calcularPrecio() {
        double precioPorSegundo;
        switch (franja) {
            case 1: precioPorSegundo = precio1; break;
            case 2: precioPorSegundo = precio2; break;
            case 3: precioPorSegundo = precio3; break;
            default: precioPorSegundo = precio1;
        }
        return getDuracion() * precioPorSegundo;
    }

    @Override
    public String toString() {
        return "LLamadaProvincial [Origen: " + getNumOrigen() +
               ", Destino: " + getNumDestino() +
               ", Duración: " + getDuracion() + "s" +
               ", Franja: " + franja +
               ", Precio: " + String.format("%.2f", calcularPrecio()) + "€]";
    }
}
