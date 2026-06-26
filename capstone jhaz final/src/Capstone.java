public class Capstone {
    public static void main(String[] args) {
        
        ValidadorDeParametros validador = new ValidadorDeParametros(args);
        validador.imprimirParametros();

        //java Capstone w=10 h=10 g=20 s=500 n=2 m=rnd
        //java Capstone w=5 h=5 g=20 s=500 n=1 m=01030#201#0003##
        //java Capstone w=5 h=5 g=20 s=500  n=1 m=01030#201#0003##
        //java Capstone w=5 h=12  n=1
        //java Capstone w=5 h=5 m=00010#00320#00110#00220#00000 g=15 n=4 s=1000
        //Animal atrapado w=5 h=5 m=00100#00300#03230#00300#00000 g=8 n=1 s=500
        //Caravana w=10 h=10 m=0000000000#0000000000#0000000000#1111111111#0000000000#2020000000#0000000000#3333333333#0000000000#0000000000 g=18 n=1 s=250

        if (args.length == 0) {
            System.out.println("No se paso ningun parametro");
            return;
        }

        if (!validador.todosObligatoriosValidos()) {
            System.out.println("Error: parametros invalidos");
            return;
        }

        Mapa mapa = new Mapa(Integer.parseInt(validador.getAnchoMapa()), Integer.parseInt(validador.getAltoMapa()), validador.getMapaInicialTexto());
        mapa.inicializarMapa(validador.getMapaInicialTexto());

        SimulacionGeneraciones simulacion = new SimulacionGeneraciones(mapa, Integer.parseInt(validador.getNumeroGeneraciones()), Integer.parseInt(validador.getTiempoEntreGeneraciones()), Integer.parseInt(validador.getDireccionMovimientoAnimales()));
        simulacion.ejecutar();
    }
}