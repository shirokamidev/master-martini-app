package cl.duoc.mastermartini.archivos.service;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Map;
import javax.imageio.ImageIO;
import javax.imageio.stream.ImageInputStream;
import org.springframework.http.HttpStatus;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

final class FormatoArchivo {

    private static final Map<String, String> EXTENSIONES = Map.ofEntries(
            Map.entry("image/jpeg", "jpg"), Map.entry("image/png", "png"),
            Map.entry("image/gif", "gif"), Map.entry("image/webp", "webp"),
            Map.entry("video/mp4", "mp4"), Map.entry("video/quicktime", "mov"),
            Map.entry("video/x-matroska", "mkv"), Map.entry("video/webm", "webm"),
            Map.entry("video/3gpp", "3gp"), Map.entry("video/3gpp2", "3g2"),
            Map.entry("video/x-msvideo", "avi"), Map.entry("video/mpeg", "mpeg"),
            Map.entry("video/mp2t", "ts"));

    private FormatoArchivo() {
    }

    static boolean permitido(String tipo) {
        return tipo != null && EXTENSIONES.containsKey(tipo);
    }

    static String extension(String tipo) {
        return EXTENSIONES.get(tipo);
    }

    static String validar(MultipartFile archivo) throws IOException {
        String declarado = archivo.getContentType();
        String tipo = declarado == null ? "" : declarado.toLowerCase(Locale.ROOT);
        if (!permitido(tipo)) {
            throw formatoInvalido();
        }
        byte[] cabecera;
        try (InputStream contenido = archivo.getInputStream()) {
            cabecera = contenido.readNBytes(512);
        }
        if (!coincide(tipo, cabecera)) {
            throw formatoInvalido();
        }
        if (tipo.equals("image/jpeg") || tipo.equals("image/png") || tipo.equals("image/gif")) {
            validarImagen(archivo);
        }
        return tipo;
    }

    private static void validarImagen(MultipartFile archivo) throws IOException {
        try (InputStream contenido = archivo.getInputStream();
                ImageInputStream imagen = ImageIO.createImageInputStream(contenido)) {
            if (imagen == null) {
                throw formatoInvalido();
            }
            var lectores = ImageIO.getImageReaders(imagen);
            if (!lectores.hasNext()) {
                throw formatoInvalido();
            }
            var lector = lectores.next();
            try {
                lector.setInput(imagen, true, true);
                long ancho = lector.getWidth(0);
                long alto = lector.getHeight(0);
                if (ancho <= 0 || alto <= 0 || ancho * alto > 25000000L) {
                    throw formatoInvalido();
                }
                if (lector.read(0) == null) {
                    throw formatoInvalido();
                }
            } finally {
                lector.dispose();
            }
        } catch (IOException | IllegalArgumentException error) {
            throw formatoInvalido();
        }
    }

    static boolean coincide(String tipo, byte[] b) {
        return switch (tipo) {
            case "image/jpeg" -> bytes(b, 0, 255, 216, 255);
            case "image/png" -> bytes(b, 0, 137, 80, 78, 71, 13, 10, 26, 10);
            case "image/gif" -> texto(b, 0, "GIF87a") || texto(b, 0, "GIF89a");
            case "image/webp" -> texto(b, 0, "RIFF") && texto(b, 8, "WEBP")
                    && (texto(b, 12, "VP8 ") || texto(b, 12, "VP8L") || texto(b, 12, "VP8X"));
            case "video/mp4", "video/quicktime", "video/3gpp", "video/3gpp2" ->
                    b.length >= 16 && texto(b, 4, "ftyp");
            case "video/x-matroska", "video/webm" -> bytes(b, 0, 26, 69, 223, 163);
            case "video/x-msvideo" -> texto(b, 0, "RIFF") && texto(b, 8, "AVI ");
            case "video/mpeg" -> bytes(b, 0, 0, 0, 1, 186) || bytes(b, 0, 0, 0, 1, 179);
            case "video/mp2t" -> bytes(b, 0, 71) && bytes(b, 188, 71) && bytes(b, 376, 71);
            default -> false;
        };
    }

    private static boolean texto(byte[] datos, int inicio, String texto) {
        byte[] esperado = texto.getBytes(StandardCharsets.US_ASCII);
        if (datos.length < inicio + esperado.length) {
            return false;
        }
        for (int i = 0; i < esperado.length; i++) {
            if (datos[inicio + i] != esperado[i]) {
                return false;
            }
        }
        return true;
    }

    private static boolean bytes(byte[] datos, int inicio, int... esperado) {
        if (datos.length < inicio + esperado.length) {
            return false;
        }
        for (int i = 0; i < esperado.length; i++) {
            if (Byte.toUnsignedInt(datos[inicio + i]) != esperado[i]) {
                return false;
            }
        }
        return true;
    }

    private static ResponseStatusException formatoInvalido() {
        return new ResponseStatusException(HttpStatus.UNSUPPORTED_MEDIA_TYPE,
                "El contenido del archivo no corresponde a una imagen o video compatible.");
    }
}
