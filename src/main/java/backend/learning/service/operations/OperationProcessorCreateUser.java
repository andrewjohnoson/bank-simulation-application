package backend.learning.service.operations;

import backend.learning.service.user.CreateUserWithAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Scanner;

@Component
@Order(1)
public class OperationProcessorCreateUser implements OperationProcessor {

    private final Scanner scanner;
    private final CreateUserWithAccountService createUserWithAccountService;

    @Autowired
    public OperationProcessorCreateUser(
            Scanner scanner,
            CreateUserWithAccountService createUserWithAccountService
    ) {
        this.scanner = scanner;
        this.createUserWithAccountService = createUserWithAccountService;
    }

    @Override
    public void process() {
        System.out.println("Создание аккаунта");
        System.out.print("Введите логин: ");
        String inputLogin = scanner.nextLine();

        try {
            createUserWithAccountService.createUser(inputLogin);
        } catch (IllegalArgumentException | IOException | NullPointerException e) {
            System.out.println("Не удалось создать пользователя. " + e.getMessage());
        }
    }

    @Override
    public OperationType getOperationType() {
        return OperationType.USER_CREATE;
    }
}
