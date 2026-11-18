package cl.duoc.mastermartini.comunicaciones;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@org.springframework.cloud.openfeign.EnableFeignClients
@SpringBootApplication
public class MsComunicacionesApplication {

    public static void main(String[] args) {
        SpringApplication.run(MsComunicacionesApplication.class, args);
    }
}
