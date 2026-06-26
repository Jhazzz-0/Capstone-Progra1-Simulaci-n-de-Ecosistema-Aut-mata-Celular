public class SimulacionGeneraciones {
    
    private Mapa mapa;
    private int numeroGeneraciones;
    private int tiempoEntreGeneraciones;
    private int direccionAnimales;

    public SimulacionGeneraciones(Mapa mapa, int numeroGeneraciones, int tiempoEntreGeneraciones, int direccionAnimales) {
        this.mapa = mapa;
        this.numeroGeneraciones = numeroGeneraciones;
        this.tiempoEntreGeneraciones = tiempoEntreGeneraciones;
        this.direccionAnimales = direccionAnimales;
    }

    public void ejecutar() {
        int generacionActual = 0;

        imprimirGeneracionInicial();
        esperar();

        generacionActual++;
        while (numeroGeneraciones == 0 || generacionActual <= numeroGeneraciones) {
            aplicarReglas(generacionActual);
            //impares nacen animales
            //pares se mueven
            //cada 3 generaciones el agua crece

            if (numeroGeneraciones != 0 && generacionActual == numeroGeneraciones) {
                mapa.vaciarMapa();
            }

            System.out.println("Generacion " + generacionActual + ":");
            mapa.imprimirMapaConSimbolos();

            esperar();
            generacionActual++;
        }
    }

    private void imprimirGeneracionInicial() {
        System.out.println("Poblacion inicial:");
        mapa.imprimirMapaConSimbolos();
    }

    private void aplicarReglas(int generacionActual) {
        if (generacionActual % 2 != 0) {
            mapa.aplicarReglasArbolesYSupervivencia();
            mapa.aplicarNacimientoAnimales();
        } else {
            mapa.aplicarReglasArbolesYSupervivencia();
            mapa.moverAnimales(direccionAnimales);
        }

        if (generacionActual % 3 == 0) {
            mapa.aplicarReglasAgua();
        }
    }

    private void esperar() {
        try {
            Thread.sleep(tiempoEntreGeneraciones);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
