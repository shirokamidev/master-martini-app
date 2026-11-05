package cl.duoc.mastermartini.registry;

import java.io.InputStream;
import java.util.Properties;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RegistryConfiguracionTest {

    @Test
    void configuracionCoherenteConLaArquitectura() throws Exception {
        Properties propiedades = new Properties();
        try (InputStream archivo = getClass().getResourceAsStream("/application.properties")) {
            assertNotNull(archivo);
            propiedades.load(archivo);
        }
        assertEquals("8761", propiedades.getProperty("server.port"));
        assertEquals("false", propiedades.getProperty("eureka.client.register-with-eureka"));
        assertEquals("false", propiedades.getProperty("eureka.client.fetch-registry"));
    }
}
