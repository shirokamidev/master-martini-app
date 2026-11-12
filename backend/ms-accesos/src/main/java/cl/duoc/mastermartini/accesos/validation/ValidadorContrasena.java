package cl.duoc.mastermartini.accesos.validation;

import java.nio.charset.StandardCharsets;

public final class ValidadorContrasena {

    private ValidadorContrasena() {
    }

    public static boolean esValida(String clave) {
        if (clave == null || clave.length() < 6 || clave.length() > 72
                || clave.getBytes(StandardCharsets.UTF_8).length > 72) {
            return false;
        }

        for (int indice = 0; indice < clave.length(); indice++) {
            char caracter = clave.charAt(indice);

            if (Character.isWhitespace(caracter) || Character.isSpaceChar(caracter)) {
                return false;
            }
        }

        return true;
    }
}
