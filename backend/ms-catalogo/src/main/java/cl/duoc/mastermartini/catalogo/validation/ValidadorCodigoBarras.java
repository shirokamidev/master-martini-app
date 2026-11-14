package cl.duoc.mastermartini.catalogo.validation;

public final class ValidadorCodigoBarras {

    private ValidadorCodigoBarras() {
    }

    public static boolean esValido(String codigo) {
        if (codigo == null || codigo.isEmpty()) {
            return true;
        }

        if (!codigo.matches("[0-9]{13}")) {
            return false;
        }

        int suma = 0;

        for (int indice = 0; indice < 12; indice++) {
            int multiplicador = 1;

            if (indice % 2 != 0) {
                multiplicador = 3;
            }

            suma += Character.digit(codigo.charAt(indice), 10) * multiplicador;
        }

        int digitoControl = (10 - suma % 10) % 10;

        return digitoControl == Character.digit(codigo.charAt(12), 10);
    }
}
