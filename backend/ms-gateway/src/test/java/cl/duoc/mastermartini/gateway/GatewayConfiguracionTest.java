package cl.duoc.mastermartini.gateway;

import java.io.InputStream;
import java.util.Properties;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GatewayConfiguracionTest {

    @Test
    void configuracionCoherenteConLaArquitectura() throws Exception {
        Properties propiedades = new Properties();
        try (InputStream archivo = getClass().getResourceAsStream("/application.properties")) {
            assertNotNull(archivo);
            propiedades.load(archivo);
        }
        assertEquals("8080", propiedades.getProperty("server.port"));
        for (int indice = 0; indice < 8; indice++) {
            String prefijo = "spring.cloud.gateway.server.webflux.routes[" + indice + "]";
            String rutas = propiedades.getProperty(prefijo + ".predicates[0]");
            assertNotNull(rutas);
            assertFalse(rutas.contains("/api/v1/referencias"));
            assertTrue(propiedades.getProperty(prefijo + ".uri").startsWith("lb://ms-"));
        }
        assertEquals("false", propiedades.getProperty("spring.cloud.gateway.server.webflux.discovery.locator.enabled"));
    }
}
