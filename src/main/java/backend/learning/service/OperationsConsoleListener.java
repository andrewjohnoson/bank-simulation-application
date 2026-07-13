package backend.learning.service;

import backend.learning.service.operations.OperationProcessor;
import backend.learning.service.operations.OperationType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

@Component
public class OperationsConsoleListener {

    private final Scanner scanner;
    private final Map<OperationType, OperationProcessor> operationsImplementation;

    @Autowired
    public OperationsConsoleListener(
            Scanner scanner,
            List<OperationProcessor> operations
    ) {
        this.scanner = scanner;
        this.operationsImplementation =
                operations.stream()
                        .collect(Collectors.toMap(
                                OperationProcessor::getOperationType,
                                processor -> processor,
                                (existing, replacement) -> existing,
                                LinkedHashMap::new
                        ));
    }

    public void beginningMessage() {
        System.out.println("Банковское приложение");
    }

    public void startListening() {
        while (!Thread.currentThread().isInterrupted()) {
            printOperations();
            OperationType operationType = listenNextOperation();
            if (operationType == OperationType.EXIT || operationType == null) {
                return;
            }
            processNextOperation(operationType);
        }
    }

    private OperationType listenNextOperation() {
        while (!Thread.currentThread().isInterrupted()) {
            System.out.print("Введите операцию: ");
            String answer = scanner.nextLine();
            try {
                return OperationType.valueOf(answer);
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: такой операции не существует.");
            }
        }
        return null;
    }

    private void processNextOperation(OperationType operationType) {
        OperationProcessor processor = operationsImplementation.get(operationType);
        processor.process();
    }

    private void printOperations() {
        System.out.println("Доступные операции:");
        operationsImplementation.keySet().forEach(System.out::println);
        System.out.println("EXIT");
    }
}
