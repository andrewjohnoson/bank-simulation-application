package backend.learning.service.operations;

import backend.learning.service.account.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Scanner;

@Component
@Order(5)
public class OperationProcessorDepositAccount implements OperationProcessor {

    private final Scanner scanner;
    private final AccountService accountService;

    @Autowired
    public OperationProcessorDepositAccount(Scanner scanner, AccountService accountService) {
        this.scanner = scanner;
        this.accountService = accountService;
    }

    @Override
    public void process() {
        System.out.println("Пополнение счёта.");
        System.out.print("Введите ID счёта: ");

        long accountId;
        try {
            accountId = Long.parseLong(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Введено некорректное число.");
            return;
        }

        System.out.print("Введите сумму пополнения: ");
        int depositMoney;
        try {
            depositMoney = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Введено некорректное число.");
            return;
        }

        try {
            accountService.depositAccount(accountId, depositMoney);
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Не удалось пополнить счёт. " + e.getMessage());
        }
    }

    @Override
    public OperationType getOperationType() {
        return OperationType.ACCOUNT_DEPOSIT;
    }
}
