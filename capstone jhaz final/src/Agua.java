public class Agua extends Elemento {
    
    public Agua() {
        this.simbolo = "🌊";
    }

    @Override
    public void mover(int fila, int columna, int direccion, Elemento[][] grilla, Elemento[][] nuevaGrilla) {
        if (nuevaGrilla[fila][columna].esVacio()) {
            nuevaGrilla[fila][columna] = this;
        }
    }

    @Override
    public boolean esAgua() {
        return true;
    }

    @Override
    public Elemento clonar() {
        return new Agua();
    }

}