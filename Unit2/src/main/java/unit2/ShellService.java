package unit2;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ShellService {

    @Value("${app.shell.greeting}")
    private String greeting;

    @Value("${app.shell.user}")
    private String user;

    @PostConstruct
    public void start() {
        System.out.println("ShellService (ДЗ 1) создано");
        System.out.println(greeting + ", " + user + "!");
        System.out.println("Данные загружены из свойств");
    }

    public void run() {
        System.out.println("запущена от имени пользователя: " + user);
    }
}
