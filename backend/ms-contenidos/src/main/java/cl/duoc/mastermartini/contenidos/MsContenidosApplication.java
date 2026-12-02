package cl.duoc.mastermartini.contenidos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@org.springframework.cloud.openfeign.EnableFeignClients
@SpringBootApplication
public class MsContenidosApplication {

    public static void main(String[] args) {
        SpringApplication.run(MsContenidosApplication.class, args);
    }
}
