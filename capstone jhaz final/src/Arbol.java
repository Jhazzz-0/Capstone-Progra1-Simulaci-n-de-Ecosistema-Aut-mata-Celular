public class Arbol extends Elemento {
    
    public Arbol() {
        this.simbolo = "🌳";
    }

    @Override
    public void mover(int fila, int columna, int direccion, Elemento[][] grilla, Elemento[][] nuevaGrilla) {
        if (nuevaGrilla[fila][columna].esVacio()) {
            nuevaGrilla[fila][columna] = this;
        }
    }

    @Override
    public boolean esArbol() {
        return true;
    }

    @Override
    public Elemento clonar() {
        return new Arbol();
    }

}