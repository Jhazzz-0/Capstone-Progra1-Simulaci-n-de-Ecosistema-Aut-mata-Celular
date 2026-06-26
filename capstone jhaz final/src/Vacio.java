public class Vacio extends Elemento {
    
    public Vacio() {
        this.simbolo = "⬜";
    }

    @Override
    public void mover(int fila, int columna, int direccion, Elemento[][] grilla, Elemento[][] nuevaGrilla) {
        nuevaGrilla[fila][columna] = this;
    }

    @Override
    public boolean esOcupable() {
        return true;
    }

    @Override
    public boolean esVacio() {
        return true;
    }

    @Override
    public Elemento clonar() {
        return new Vacio();
    }

}