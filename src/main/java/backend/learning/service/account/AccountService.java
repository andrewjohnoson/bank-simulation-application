package backend.learning.service.account;

import backend.learning.model.Account;
import backend.learning.model.User;
import backend.learning.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class AccountService {
    private final AccountRepository accountRepository;

    @Value("${account.start-value}")
    private Integer startAccountValue;

    @Value("${account.start-status}")
    private String startAccountStatus;

    @Value("${account.new-status}")
    private String newAccountStatus;

    @Value("${bank.commission}")
    private float commission;

    @Autowired
    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public void saveUserAccounts(List<User> userList) throws IOException {
        List<Account> accountList = userList.stream()
                .flatMap(element -> element.getAccountList().stream())
                .toList();

        try {
            accountRepository.writeAccounts(accountList);
        } catch (IOException e) {
            System.out.println("Не удалось сохранить счета.");
            throw new IOException(e);
        }
    }

    public Account getStartAccount(Long newAccountId, Long newUserId) {
        return new Account(newAccountId, newUserId, startAccountValue, startAccountStatus);
    }

    public Account getNewAccount(Long userId) {
        Long newAccountId = Math.abs(ThreadLocalRandom.current().nextLong());
        return new Account(newAccountId, userId, startAccountValue, newAccountStatus);
    }

    public Account createAccount(Long userId) throws IOException {
        Account newAccount = getNewAccount(userId);
        accountRepository.saveAccount(newAccount);
        return newAccount;
    }

    public void closeTransferMoney(Account fromAccount, Account toAccount) {
        Integer fromAccountMoney = fromAccount.getMoneyAmount();
        Integer toAccountMoney = toAccount.getMoneyAmount();
        toAccountMoney += fromAccountMoney;
        toAccount.setMoneyAmount(toAccountMoney);
    }

    public void transferMoney(
            Long fromAccountId,
            Long toAccountId,
            Integer moneyAmount
    ) throws IOException, IllegalArgumentException{
        Account fromAccount = accountRepository.findAccount(fromAccountId);
        Account toAccount = accountRepository.findAccount(toAccountId);

        if (moneyAmount < 0) {
            throw new IllegalArgumentException("Количество денег – число положительное.");
        }

        if (moneyAmount > fromAccount.getMoneyAmount()) {
            throw new IllegalArgumentException("Денежных средств на счету отправителя недостаточно.");
        }

        if (fromAccount.getUserId().equals(toAccount.getUserId())) {
            fromAccount.withdrawMoney(moneyAmount);
            toAccount.addMoney(moneyAmount);
        } else {
            fromAccount.withdrawMoney(moneyAmount);
            toAccount.addMoney((int) (moneyAmount * (1 - commission / 100.0f)));
        }

        accountRepository.updateAccount(fromAccountId, fromAccount);
        accountRepository.updateAccount(toAccountId, toAccount);

        System.out.println("Деньги переведены.");
    }

    public void closeAccount(Long accountId) throws IOException, IllegalArgumentException {
        Account foundAccount = accountRepository.findAccount(accountId);

        if (foundAccount.getStatus().equals(startAccountStatus)) {
            throw new IllegalArgumentException("Данный счёт является базовым. Его закрытие невохможно.");
        }

        Long userId = foundAccount.getUserId();
        Account baseAccount = accountRepository.findBaseAccount(userId);

        closeTransferMoney(foundAccount, baseAccount);

        Long foundAccountId = foundAccount.getId();
        accountRepository.removeAccount(foundAccountId);
    }

    public void depositAccount(Long accountId, Integer depositMoney)
            throws IOException, IllegalArgumentException {

        Account account;
        try {
            account = accountRepository.findAccount(accountId);
        } catch (IllegalArgumentException e) {
            System.out.println("Нет такого счёта.");
            return;
        }

        if (depositMoney <= 0) {
            throw new IllegalArgumentException("Количество денег – число положительное.");
        }

        account.addMoney(depositMoney);
        accountRepository.updateAccount(accountId, account);
        System.out.println("Счёт пополнен.");
    }

    public void withdrawAccount(Long accountId, Integer withdrawMoney)
            throws IOException, IllegalArgumentException {
        Account account;
        try {
            account = accountRepository.findAccount(accountId);
        } catch (IllegalArgumentException e) {
            System.out.println("Нет такого счёта.");
            return;
        }

        if (withdrawMoney <= 0) {
            throw new IllegalArgumentException("Количество денег – число положительное.");
        }

        if (withdrawMoney > account.getMoneyAmount()) {
            throw new IllegalArgumentException("Денег на счёте не хватает.");
        }

        account.withdrawMoney(withdrawMoney);

        accountRepository.updateAccount(accountId, account);
        System.out.println("Деньги сняты.");
    }
}
