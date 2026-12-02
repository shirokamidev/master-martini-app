package cl.duoc.mastermartini.ubicaciones;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@org.springframework.cloud.openfeign.EnableFeignClients
@SpringBootApplication
public class MsUbicacionesApplication {

    public static void main(String[] args) {
        SpringApplication.run(MsUbicacionesApplication.class, args);
    }
}
