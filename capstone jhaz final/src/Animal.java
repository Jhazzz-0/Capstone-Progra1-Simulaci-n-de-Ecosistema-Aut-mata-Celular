public class Animal extends Elemento{
    public static final int DERECHA = 1;
    public static final int ABAJO = 2;
    public static final int IZQUIERDA = 3;
    public static final int ARRIBA = 4;

    public Animal() {
        this.simbolo = "🐒";
    }

    @Override
    public void mover(int fila, int columna, int direccion, Elemento[][] grilla, Elemento[][] nuevaGrilla) {

        int nuevaFila = fila;
        int nuevaColumna = columna;

        switch (direccion) {
            case 1 -> nuevaColumna++;
            case 2 -> nuevaFila++;
            case 3 -> nuevaColumna--;
            case 4 -> nuevaFila--;
        }

        if (!estaDentroDelMapa(nuevaFila, nuevaColumna, grilla)) {
            nuevaGrilla[fila][columna] = this;
            return;
        }

        Elemento destino = grilla[nuevaFila][nuevaColumna];
        
        if (destino.esVacio() || destino.esArbol()) {
            if (nuevaGrilla[nuevaFila][nuevaColumna].esVacio()) {
                nuevaGrilla[nuevaFila][nuevaColumna] = this;
            } else {
                nuevaGrilla[fila][columna] = this;
            }
        } else {
            nuevaGrilla[fila][columna] = this;
        }
    }

    private boolean estaDentroDelMapa(int fila, int columna, Elemento[][] grilla) {
        return fila >= 0 && fila < grilla.length && 
            columna >= 0 && columna < grilla[0].length;
    }

    @Override
    public boolean esAnimal() {
        return true;
    }
    
    @Override
    public Elemento clonar() {
        return new Animal();
    }
}