public class Practica2 {
    public static void main(String[] args) {

        Centralita centralita = new Centralita();

        // Llamadas locales
        LLamadaLocal local1 = new LLamadaLocal("600111222", "600333444", 60);
        LLamadaLocal local2 = new LLamadaLocal("611000001", "622000002", 120);

        // Llamadas provinciales en distintas franjas
        LLamadaProvincial prov1 = new LLamadaProvincial("633100200", "644200300", 45, 1);
        LLamadaProvincial prov2 = new LLamadaProvincial("655300400", "666400500", 90, 2);
        LLamadaProvincial prov3 = new LLamadaProvincial("677500600", "688600700", 30, 3);

        // Registrar llamadas en la centralita
        centralita.registrarLlamada(local1);
        centralita.registrarLlamada(local2);
        centralita.registrarLlamada(prov1);
        centralita.registrarLlamada(prov2);
        centralita.registrarLlamada(prov3);

        // Informe final
        System.out.println("\n--- INFORME CENTRALITA ---");
        System.out.println("Total de llamadas: " + centralita.getTotalLlamadas());
        System.out.printf("Facturación total: %.2f€%n", centralita.getTotalFacturado());
    }
}
