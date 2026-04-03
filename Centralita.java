public class Centralita {
    private int cont;
    private double acum;

    public Centralita() {
        this.cont = 0;
        this.acum = 0.0;
    }

    public int getTotalLlamadas() {
        return cont;
    }

    public double getTotalFacturado() {
        return acum;
    }

    public void registrarLlamada(LLamada llamada) {
        cont++;
        acum += llamada.calcularPrecio();
        System.out.println(llamada);
    }
}
