package backend.learning.service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ConsoleListenerThread {

    private final OperationsConsoleListener consoleListener;
    private Thread consoleListenerThread;

    @Autowired
    public ConsoleListenerThread(OperationsConsoleListener consoleListener) {
        this.consoleListener = consoleListener;
    }

    @PostConstruct
    public void postConstruct() {
        consoleListenerThread = new Thread(() -> {
            consoleListener.beginningMessage();
            consoleListener.startListening();
        });
        consoleListenerThread.start();
    }

    @PreDestroy
    public void preDestroy() {
        consoleListenerThread.interrupt();
    }
}
