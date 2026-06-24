package unit1.log;

import org.springframework.stereotype.Component;

@Component
public class LLogger implements ILogger {
    @Override
    public void log(String log) {
        System.out.println("L: " + log.toLowerCase());
    }
}
