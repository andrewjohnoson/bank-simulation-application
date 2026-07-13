package backend.learning.service.operations;

import backend.learning.service.user.CreateAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Scanner;

@Component
@Order(3)
public class OperationProcessorCreateAccount implements OperationProcessor {

    private final Scanner scanner;
    private final CreateAccountService createAccountService;

    @Autowired
    public OperationProcessorCreateAccount(
            Scanner scanner,
            CreateAccountService createAccountService) {
        this.scanner = scanner;
        this.createAccountService = createAccountService;
    }

    @Override
    public void process() {
        System.out.println("Создание нового счёта.");
        System.out.print("Введите ID пользователя: ");

        long userId;
        try {
            userId = Long.parseLong(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Введено некорректное число.");
            return;
        }

        try {
            createAccountService.createAccount(userId);
        } catch (NullPointerException | IOException | IllegalArgumentException e) {
            System.out.println("Не удалось создать счёт. " + e.getMessage());
        }
    }

    @Override
    public OperationType getOperationType() {
        return OperationType.ACCOUNT_CREATE;
    }
}
