package backend.learning.repository;

import backend.learning.model.Account;
import com.fasterxml.jackson.databind.MappingIterator;
import com.fasterxml.jackson.dataformat.csv.CsvMapper;
import com.fasterxml.jackson.dataformat.csv.CsvSchema;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Repository
public class AccountRepository {

    @Value("${file.accounts}")
    private String filePath;

    @Value("${account.start-status}")
    private String startAccountStatus;

    private final CsvMapper mapper;
    private final CsvSchema schema;

    @Autowired
    public AccountRepository(CsvMapper mapper) {
        this.mapper = mapper;
        schema = mapper.schemaFor(Account.class).withHeader();
    }

    public List<Account> readAccounts() throws IOException{
        try (MappingIterator<Account> it = mapper.readerFor(Account.class)
                .with(schema)
                .readValues(new File(filePath))) {
            return it.readAll();
        }
    }

    public void writeAccounts(List<Account> accountList) throws IOException {
        mapper.writer(schema).writeValue(new File(filePath), accountList);
    }

    public void saveAccount(Account newAccount) throws IOException, NullPointerException {
        if (newAccount == null) {
            throw new NullPointerException();
        }

        List<Account> accountList = readAccounts();
        accountList.add(newAccount);
        writeAccounts(accountList);
    }

    public Account findBaseAccount(Long userId) throws IOException, IllegalArgumentException {
        List<Account> accountList = readAccounts();
        Optional<Account> baseAccount = accountList.stream()
                .filter(account ->
                        account.getStatus().equals(startAccountStatus) &&
                                account.getUserId().equals(userId)).findFirst();

        if (baseAccount.isPresent()) {
            return baseAccount.get();
        } else {
            throw new IllegalArgumentException("Базовый счёт не найден.");
        }
    }

    public Account findAccount(Long accountId) throws IOException, IllegalArgumentException {
        List<Account> accountList = readAccounts();
        Optional<Account> foundAccount = accountList.stream()
                .filter(account -> account.getId()
                        .equals(accountId))
                .findFirst();

        if (foundAccount.isPresent()) {
            return foundAccount.get();
        } else {
            throw new IllegalArgumentException("Не найден счёт.");
        }
    }

    public void removeAccount(Long accountId) throws IOException, IllegalArgumentException {
        List<Account> accountList = readAccounts();
        boolean isRemoved = accountList.removeIf(account -> account.getId().equals(accountId));

        if (!isRemoved) {
            throw new IllegalArgumentException("Аккаунт для удаления не найден.");
        }

        writeAccounts(accountList);
    }

    public void updateAccount(Long updateAccountId, Account replacementAccount) throws IOException {
        List<Account> accountList = readAccounts();
        boolean isUpdated = false;

        for (int i = 0; i < accountList.size(); i++) {
            if (accountList.get(i).getId().equals(updateAccountId)) {
                accountList.set(i, replacementAccount);
                isUpdated = true;
                break;
            }
        }

        if (!isUpdated) {
            throw new IllegalArgumentException("Аккаунт с ID " + updateAccountId + " не найден для обновления.");
        }

        writeAccounts(accountList);
    }
}
