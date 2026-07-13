package backend.learning.service.operations;

import backend.learning.service.account.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Scanner;

@Component
@Order(4)
public class OperationProcessorCloseAccount implements OperationProcessor {
    private final Scanner scanner;
    private final AccountService accountService;

    @Autowired
    public OperationProcessorCloseAccount(
            Scanner scanner,
            AccountService accountService
    ) {
        this.scanner = scanner;
        this.accountService = accountService;
    }

    @Override
    public void process() {
        System.out.println("Закрытие счёта.");
        System.out.print("Введите ID счёта: ");

        long accountId;

        try {
            accountId = Long.parseLong(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Введено некорректное число.");
            return;
        }

        try {
            accountService.closeAccount(accountId);
            System.out.println("Счёт закрыт.");
        } catch (IllegalArgumentException | IOException e) {
            System.out.println("Невозможно закрыть счёт. " + e.getMessage());
        }
    }

    @Override
    public OperationType getOperationType() {
        return OperationType.ACCOUNT_CLOSE;
    }
}
