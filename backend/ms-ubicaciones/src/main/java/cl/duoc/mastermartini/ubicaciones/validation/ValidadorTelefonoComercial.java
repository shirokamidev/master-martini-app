package cl.duoc.mastermartini.ubicaciones.validation;

public final class ValidadorTelefonoComercial {

    private ValidadorTelefonoComercial() {
    }

    public static boolean esValido(String telefono) {
        if (telefono == null || telefono.isBlank()) {
            return true;
        }

        String numero = telefono.trim().replace(" ", "");

        return numero.matches("\\+56(?:[2-79][0-9]{8}|800[0-9]{6})")
                || numero.matches("600[0-9]{7}");
    }
}
