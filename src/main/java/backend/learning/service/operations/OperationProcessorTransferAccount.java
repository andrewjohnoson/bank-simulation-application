package backend.learning.service.operations;

import backend.learning.service.account.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Scanner;

@Component
@Order(6)
public class OperationProcessorTransferAccount implements OperationProcessor {

    private final Scanner scanner;
    private final AccountService accountService;

    @Autowired
    public OperationProcessorTransferAccount(Scanner scanner, AccountService accountService) {
        this.scanner = scanner;
        this.accountService = accountService;
    }

    @Override
    public void process() {
        System.out.println("Пополнение счёта.");
        System.out.print("Введите ID счёта отправителя: ");

        long fromAccountId;
        try {
            fromAccountId = Long.parseLong(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Введено некорректное число.");
            return;
        }

        System.out.print("Введите ID счёта получателя: ");
        long toAccountId;
        try {
            toAccountId = Long.parseLong(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Введено некорректное число.");
            return;
        }

        System.out.print("Введите сумму пополнения: ");
        int moneyAmount;
        try {
            moneyAmount = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Введено некорректное число.");
            return;
        }

        try {
            accountService.transferMoney(fromAccountId, toAccountId, moneyAmount);

        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Не удалось перевести деньги. " + e.getMessage());
        }
    }

    @Override
    public OperationType getOperationType() {
        return OperationType.ACCOUNT_TRANSFER;
    }
}
