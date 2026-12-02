package cl.duoc.mastermartini.ubicaciones.validation;

public final class RutChileno {

    private RutChileno() {
    }

    public static boolean esValido(String numero, String digito) {
        if ((numero == null || numero.isBlank()) && (digito == null || digito.isBlank())) {
            return true;
        }

        if (numero == null || digito == null || !numero.matches("[0-9]{7,8}")
                || !digito.matches("[0-9Kk]")) {
            return false;
        }

        int suma = 0;
        int multiplicador = 2;

        for (int indice = numero.length() - 1; indice >= 0; indice--) {
            suma += Character.digit(numero.charAt(indice), 10) * multiplicador;
            multiplicador++;

            if (multiplicador == 8) {
                multiplicador = 2;
            }
        }

        int resultado = 11 - suma % 11;
        char esperado;

        if (resultado == 11) {
            esperado = '0';
        } else if (resultado == 10) {
            esperado = 'K';
        } else {
            esperado = Character.forDigit(resultado, 10);
        }

        return Character.toUpperCase(digito.charAt(0)) == esperado;
    }
}
