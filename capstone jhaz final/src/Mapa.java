import java.util.Random;

public class Mapa {
    
    private Elemento[][] grillaEcosistema;
    private int anchoMapa;
    private int altoMapa;
    private static final int RADIO_VECINDARIO_INMEDIATO = 1;
    private static final int RADIO_VECINDARIO_EXTERNO = 2;

    public Mapa(int anchoMapa, int altoMapa, String textoMapaInicial) {
        this.anchoMapa = anchoMapa;
        this.altoMapa = altoMapa;
        grillaEcosistema = new Elemento[altoMapa][anchoMapa];
    }

    public void inicializarMapa(String textoMapaInicial) {
        if (textoMapaInicial.equals("rnd")) {
            generarMapaAleatorio();
        } else {
            generarMapaDesdeTexto(textoMapaInicial);
        }
    }

    private void generarMapaAleatorio() {
        Random random = new Random();
        for (int fila = 0; fila < altoMapa; fila++) {
            for (int columna = 0; columna < anchoMapa; columna++) {
                int tipo = random.nextInt(4);
                asignarElemento(fila, columna, tipo);
            }
        }
    }

    private void generarMapaDesdeTexto(String textoMapaInicial) {
        String[] filasTexto = textoMapaInicial.split("#");

        for (int indiceFila = 0; indiceFila < altoMapa; indiceFila++) {
            String contenidoFila;
            if (indiceFila < filasTexto.length) {
                contenidoFila = filasTexto[indiceFila];
            } else {
                contenidoFila = "";
            }
            
            for (int indiceColumna = 0; indiceColumna < anchoMapa; indiceColumna++) {
                int tipoElemento = 0;
                if (indiceColumna < contenidoFila.length()) {
                    char caracterCelda = contenidoFila.charAt(indiceColumna);
                    if (caracterCelda >= '0' && caracterCelda <= '3') {
                        tipoElemento = caracterCelda - '0';
                    }
                }
                asignarElemento(indiceFila, indiceColumna, tipoElemento);
            }
        }
    }

    public void vaciarMapa() {
        for (int fila = 0; fila < altoMapa; fila++) {
            for (int columna = 0; columna < anchoMapa; columna++) {
                grillaEcosistema[fila][columna] = new Vacio();
            }
        }
    }

    public void asignarElemento(int fila, int columna, int tipo) {
        switch (tipo) {
            case 1-> {
                grillaEcosistema[fila][columna] = new Arbol();
            }
            case 2-> {
                grillaEcosistema[fila][columna] = new Animal();
            }
            case 3-> {
                grillaEcosistema[fila][columna] = new Agua();
            }
            default-> {
                grillaEcosistema[fila][columna] = new Vacio();
            }
        }
    }

    public void imprimirMapaConSimbolos() {
        for (int fila = 0; fila < altoMapa; fila++) {
            for (int columna = 0; columna < anchoMapa; columna++) {
                System.out.print(grillaEcosistema[fila][columna].getSimbolo() + " ");
            }
            System.out.println();
        }
    }
    
    public void moverAnimales(int direccion) {
        Elemento[][] nuevaGrilla = new Elemento[altoMapa][anchoMapa];

        for (int fila = 0; fila < altoMapa; fila++) {
            for (int columna = 0; columna < anchoMapa; columna++) {
                nuevaGrilla[fila][columna] = new Vacio();
            }

        }

        for (int fila = 0; fila < altoMapa; fila++) {
            for (int columna = 0; columna < anchoMapa; columna++) {
                Elemento celda = grillaEcosistema[fila][columna];
                if (celda.esAnimal()) {
                    celda.mover(fila, columna, direccion, grillaEcosistema, nuevaGrilla);
                }
            }
        }

        for (int fila = 0; fila < altoMapa; fila++) {
            for (int columna = 0; columna < anchoMapa; columna++) {
                if (nuevaGrilla[fila][columna].esVacio()) {
                    Elemento original = grillaEcosistema[fila][columna];
                    if (original.esAgua() || original.esArbol()) {
                        nuevaGrilla[fila][columna] = original;
                    }
                }
            }
        }

        grillaEcosistema = nuevaGrilla;
    }

    public void aplicarReglasArbolesYSupervivencia() {
        Elemento[][] nuevaGrilla = new Elemento[altoMapa][anchoMapa];

        for (int fila = 0; fila < altoMapa; fila++) {
            for (int columna = 0; columna < anchoMapa; columna++) {
                Elemento celda = grillaEcosistema[fila][columna];

                if (celda.esVacio()) {
                    if (contarArbolesVecindarioInmediato(fila, columna) >= 2) {
                        nuevaGrilla[fila][columna] = new Arbol();
                    } else {
                        nuevaGrilla[fila][columna] = new Vacio();
                    }
                } else if (celda.esArbol()) {//supervivencia arbgol
                    if (hayAguaEnVecindario(fila, columna)) {
                        nuevaGrilla[fila][columna] = new Arbol();
                    } else {
                        nuevaGrilla[fila][columna] = new Vacio();
                    }
                } else if (celda.esAgua()) {//se mantiene
                    nuevaGrilla[fila][columna] = new Agua();
                } else if (celda.esAnimal()) {//el animal sobrevive regla de supervivcencia 
                    if (hayArbolEnVecindario(fila, columna) && hayAguaEnVecindario(fila, columna)) {
                        nuevaGrilla[fila][columna] = new Animal();
                    } else {
                        nuevaGrilla[fila][columna] = new Vacio();
                    }
                }
            }
        }

        grillaEcosistema = nuevaGrilla;
    }

    public void aplicarNacimientoAnimales() {
        Elemento[][] nuevaGrilla = copiarGrilla();

        for (int fila = 0; fila < altoMapa; fila++) {
            for (int columna = 0; columna < anchoMapa; columna++) {
                if (grillaEcosistema[fila][columna].esVacio()) {
                    if (contarAnimalesVecindarioInmediato(fila, columna) == 2 && hayAguaEnVecindario(fila, columna) && hayArbolEnVecindario(fila, columna)) {
                        nuevaGrilla[fila][columna] = new Animal();
                    }
                }
            }
        }

        grillaEcosistema = nuevaGrilla;
    }


    public void aplicarReglasAgua() {
        Elemento[][] nuevaGrilla = copiarGrilla();

        for (int fila = 0; fila < altoMapa; fila++) {
            for (int columna = 0; columna < anchoMapa; columna++) {
                if (grillaEcosistema[fila][columna].esVacio() && hayAguaEnVecindarioInmediatoSuperior(fila, columna)) {
                    nuevaGrilla[fila][columna] = new Agua();
                }
            }
        }

        grillaEcosistema = nuevaGrilla;
    }

    public Elemento[][] copiarGrilla() {
        Elemento[][] copia = new Elemento[altoMapa][anchoMapa];
        for (int fila = 0; fila < altoMapa; fila++) {
            for (int columna = 0; columna < anchoMapa; columna++) {
                copia[fila][columna] = grillaEcosistema[fila][columna].clonar();
            }
        }
        return copia;
    }

    public int contarArbolesVecindarioInmediato(int fila, int columna/* , int tipo*/) {
        int conteo = 0;
        for (int desplazamientoFila = -RADIO_VECINDARIO_INMEDIATO; desplazamientoFila <= RADIO_VECINDARIO_INMEDIATO; desplazamientoFila++) {
            for(int desplazamientoColumna = -RADIO_VECINDARIO_INMEDIATO; desplazamientoColumna <= RADIO_VECINDARIO_INMEDIATO; desplazamientoColumna++) {
                if (desplazamientoFila == 0 && desplazamientoColumna == 0) {
                    continue;
                }

                int filaVecina = fila + desplazamientoFila;
                int columnaVecina = columna + desplazamientoColumna;

                if (estaDentroDelMapa(filaVecina, columnaVecina) && grillaEcosistema[filaVecina][columnaVecina].esArbol()) {
                    conteo++;
                }
            }
        }

        return conteo;
    }

    public int contarAnimalesVecindarioInmediato(int fila, int columna) {
        int conteo = 0;
        for (int desplazamientoFila = -RADIO_VECINDARIO_INMEDIATO; desplazamientoFila <= RADIO_VECINDARIO_INMEDIATO; desplazamientoFila++) {
            for (int desplazamientoColumna = -RADIO_VECINDARIO_INMEDIATO; desplazamientoColumna <= RADIO_VECINDARIO_INMEDIATO; desplazamientoColumna++) {
                if (desplazamientoFila == 0 && desplazamientoColumna == 0) {
                    continue;
                }

                int filaVecina = fila + desplazamientoFila;
                int columnaVecina = columna + desplazamientoColumna;

                if (estaDentroDelMapa(filaVecina, columnaVecina) && grillaEcosistema[filaVecina][columnaVecina].esAnimal()) {
                    conteo++;
                }
            }
        }
        return conteo;

    }

    public boolean hayAguaEnVecindario(int fila, int columna) {
        for (int desplazamientoFila = -RADIO_VECINDARIO_EXTERNO; desplazamientoFila <= RADIO_VECINDARIO_EXTERNO; desplazamientoFila++) {
            for (int desplazamientoColumna = -RADIO_VECINDARIO_EXTERNO; desplazamientoColumna <= RADIO_VECINDARIO_EXTERNO; desplazamientoColumna++) {
                if (desplazamientoFila == 0 && desplazamientoColumna == 0) {
                    continue;
                }

                int filaVecina = fila + desplazamientoFila;
                int columnaVecina = columna + desplazamientoColumna;

                if (estaDentroDelMapa(filaVecina, columnaVecina) && grillaEcosistema[filaVecina][columnaVecina].esAgua()) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean hayArbolEnVecindario(int fila, int columna) {
        for (int desplazamientoFila = -RADIO_VECINDARIO_EXTERNO; desplazamientoFila <= RADIO_VECINDARIO_EXTERNO; desplazamientoFila++) {
            for (int desplazamientoColumna = -RADIO_VECINDARIO_EXTERNO; desplazamientoColumna <= RADIO_VECINDARIO_EXTERNO; desplazamientoColumna++) {
                if (desplazamientoFila == 0 && desplazamientoColumna == 0) {
                    continue;
                }
                int filaVecina = fila + desplazamientoFila;
                int columnaVecina = columna + desplazamientoColumna;

                if (estaDentroDelMapa(filaVecina, columnaVecina) && grillaEcosistema[filaVecina][columnaVecina].esArbol()) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean hayAguaEnVecindarioInmediatoSuperior(int fila, int columna) {
        int filaSuperior = fila -1;
        if (filaSuperior < 0) {
            return false;
        }

        for (int desplazamientoColumna = -RADIO_VECINDARIO_INMEDIATO; desplazamientoColumna <= RADIO_VECINDARIO_INMEDIATO; desplazamientoColumna++) {
            int columnaVecina = columna + desplazamientoColumna;
            if (estaDentroDelMapa(filaSuperior, columnaVecina) && grillaEcosistema[filaSuperior][columnaVecina].esAgua()) {
                return true;
            }
        }

        return false;
    }

    public boolean estaDentroDelMapa(int fila, int columna) {
        return fila >= 0 && fila < altoMapa && columna >= 0 && columna < anchoMapa;
    }
}
