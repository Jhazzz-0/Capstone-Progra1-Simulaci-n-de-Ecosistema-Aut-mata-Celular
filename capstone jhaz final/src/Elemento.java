public abstract class Elemento {
    
    protected String simbolo;

    public String getSimbolo() {
        return simbolo;
    }

    public abstract void mover(int fila, int columna, int direccion, Elemento[][] grilla, Elemento[][] nuevaGrilla);
    
    public abstract Elemento clonar();

    public boolean esOcupable() {
        return false;
    }

    public boolean esAnimal() {
        return false;
    }

    public boolean esArbol() {
        return false;
    }

    public boolean esAgua() {
        return false;
    }

    public boolean esVacio() {
        return false;
    }
}