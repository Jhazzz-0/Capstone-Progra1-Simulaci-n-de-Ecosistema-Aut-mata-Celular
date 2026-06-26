public class ValidadorDeParametros {
    
    private String anchoMapa = "No presente";
    private String altoMapa = "No presente";
    private String numeroGeneraciones = "No presente";
    private String tiempoEntreGeneraciones  = "No presente";
    private String direccionMovimientoAnimales = "1";
    private String mapaInicialTexto = "No presente";

    public ValidadorDeParametros(String[] argumentos) {
        procesarArgumentos(argumentos);
    }

    public final void procesarArgumentos(String[] argumentos) {

        for (String argumento : argumentos) {
            String[] partes = argumento.split("=");
            if (partes.length != 2) {
                continue;
            }

            String nombreParametro = partes[0].toLowerCase();
            String valorParametro = partes[1];

            switch (nombreParametro) {
                case "w" -> {
                    if (esEntero(valorParametro) && esUnoDe(valorParametro, 5, 10, 15, 20, 40, 80)) {
                        anchoMapa = valorParametro;
                    } else {
                        anchoMapa = "Invalido";
                    }
                }

                case "h" -> {
                    if (esEntero(valorParametro) && esUnoDe(valorParametro, 5, 10, 15, 20, 40)) {
                        altoMapa = valorParametro;
                    } else {
                        altoMapa = "Invalido";
                    }
                }

                case "g"-> {
                    if (esEntero(valorParametro)) {
                        int generaciones = Integer.parseInt(valorParametro);
                        if (generaciones >= 0 && generaciones <= 1000) {
                            numeroGeneraciones = valorParametro;
                        } else {
                            numeroGeneraciones = "Invalido";
                        }
                    } else {
                        numeroGeneraciones = "Invalido";
                    }
                }

                case "s"-> {
                    if (esEntero(valorParametro) && esUnoDe(valorParametro, 0, 250, 500, 1000, 5000)) {
                        tiempoEntreGeneraciones = valorParametro;
                    } else {
                        tiempoEntreGeneraciones = "Invalido";
                    }
                }

                case "n"-> {
                    if (valorParametro.isEmpty()) {
                        direccionMovimientoAnimales = "1";
                    } else if (esEntero(valorParametro) && esUnoDe(valorParametro, 1, 2, 3, 4)) {
                        direccionMovimientoAnimales = valorParametro;
                    } else {
                        direccionMovimientoAnimales = "Invalido";
                    }
                }

                case "m"-> {
                    if (valorParametro.equals("rnd") || valorParametro.matches("[0-3#]+")) {
                        mapaInicialTexto = valorParametro;
                    } else {
                        mapaInicialTexto = "Invalido";
                    }
                }

                default -> {
                    break;
                }
            }
        }
    }

    public void imprimirParametros() {
        System.out.println("width = [" + anchoMapa + "]");
        System.out.println("height = [" + altoMapa + "]");
        System.out.println("generations = [" + numeroGeneraciones + "]");
        System.out.println("speed = [" + tiempoEntreGeneraciones + "]");
        System.out.println("map = [" + mapaInicialTexto + "]");
        System.out.println("n = " + direccionMovimientoAnimales);
    }

    public boolean todosObligatoriosValidos() {
        return !(anchoMapa.equals("Invalido") || altoMapa.equals("Invalido") || 
        numeroGeneraciones.equals("Invalido") || tiempoEntreGeneraciones.equals("Invalido") || 
        mapaInicialTexto.equals("Invalido") || direccionMovimientoAnimales.equals("Invalido") || 
        anchoMapa.equals("No presente") || altoMapa.equals("No presente") || 
        numeroGeneraciones.equals("No presente") || tiempoEntreGeneraciones.equals("No presente") || 
        mapaInicialTexto.equals("No presente"));
    }

    public boolean esEntero(String valor) {
        if (valor.isEmpty()) {
            return false;
        }

        for (int posicionCaracter = 0; posicionCaracter < valor.length(); posicionCaracter++) {
            char caracterActual = valor.charAt(posicionCaracter);

            if (caracterActual < '0' || caracterActual > '9') {
                return false;
            }
        }
        return true;
    }

    public boolean esUnoDe(String valor, int ...permitidos) {
        int numero = Integer.parseInt(valor);
        for (int permitido : permitidos) {
            if (numero == permitido) {
                return true;
            }
        }
        return false;
    }

    public String getAnchoMapa() {
        return anchoMapa;
    }

    public String getAltoMapa() {
        return altoMapa;
    }

    public String getMapaInicialTexto() {
        return mapaInicialTexto;
    }

    public String getNumeroGeneraciones() {
        return numeroGeneraciones;
    }

    public String getTiempoEntreGeneraciones() {
        return tiempoEntreGeneraciones;
    }

    public String getDireccionMovimientoAnimales() {
        return direccionMovimientoAnimales;
    }
}