package unit2;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Configuration;

@Configuration
@SpringBootApplication
public class Main implements CommandLineRunner {
    private static final Logger log = LoggerFactory.getLogger(Main.class);

    private final ApplicationContext context;

    public Main(ApplicationContext context) {
        this.context = context;

        // ShellService
        ShellService shellService = context.getBean(ShellService.class);
        shellService.start();

        // Prototype IdGenerator
        PrototypeBean id1 = context.getBean(PrototypeBean.class);
        PrototypeBean id2 = context.getBean(PrototypeBean.class);
        PrototypeBean id3 = context.getBean(PrototypeBean.class);

        log.info("id1:" + id1.getId());
        log.info("id2:" + id2.getId());
        log.info("id3:" + id3.getId());

    }

    @Override
    public void run(String... args) throws Exception {
        log.info("Приложение запущено");


    }

    public static void main(String[] args){
        SpringApplication.run(Main.class, args);
    }

}
