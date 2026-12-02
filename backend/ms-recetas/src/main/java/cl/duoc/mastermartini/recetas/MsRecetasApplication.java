package cl.duoc.mastermartini.recetas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@org.springframework.cloud.openfeign.EnableFeignClients
@SpringBootApplication
public class MsRecetasApplication {

    public static void main(String[] args) {
        SpringApplication.run(MsRecetasApplication.class, args);
    }
}
