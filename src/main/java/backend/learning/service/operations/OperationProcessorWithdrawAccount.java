package backend.learning.service.operations;

import backend.learning.service.account.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Scanner;

@Component
@Order(7)
public class OperationProcessorWithdrawAccount implements OperationProcessor {

    private final Scanner scanner;
    private final AccountService accountService;

    @Autowired
    public OperationProcessorWithdrawAccount(
            Scanner scanner,
            AccountService accountService
    ) {
        this.scanner = scanner;
        this.accountService = accountService;
    }

    @Override
    public void process() {
        System.out.println("Снятие денег.");
        System.out.print("Введите ID счёта: ");

        long accountId;
        try {
            accountId = Long.parseLong(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Введено некорректное число.");
            return;
        }

        System.out.print("Введите сумму для снятия: ");
        int withdrawMoney;
        try {
            withdrawMoney = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Введено некорректное число.");
            return;
        }

        try {
            accountService.withdrawAccount(accountId, withdrawMoney);
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Не удалось списать средства. " + e.getMessage());
        }
    }

    @Override
    public OperationType getOperationType() {
        return OperationType.ACCOUNT_WITHDRAW;
    }
}
