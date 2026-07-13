package backend.learning.service.user;

import backend.learning.model.Account;
import backend.learning.model.User;
import backend.learning.model.UserCsv;
import backend.learning.repository.AccountRepository;
import backend.learning.repository.UserCsvRepository;
import backend.learning.service.account.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.io.IOException;
import java.util.List;

@Repository
public class UserDataService {
    private final UserCsvRepository userCsvRepository;
    private final AccountRepository accountRepository;
    private final AccountService accountService;
    private final UserMapper userMapper;

    @Autowired
    public UserDataService(
            UserCsvRepository userCsvRepository,
            AccountRepository accountRepository,
            UserMapper userMapper,
            AccountService accountService) {
        this.userCsvRepository = userCsvRepository;
        this.accountRepository = accountRepository;
        this.userMapper = userMapper;
        this.accountService = accountService;
    }

    public List<User> readUsers() throws IOException {
        List<UserCsv> userCsvList = userCsvRepository.getUserCsv();
        List<Account> accountList = accountRepository.readAccounts();
        return userMapper.fromCSV(userCsvList, accountList);
    }

    public void writeUsers(List<User> userList) throws IOException {
        accountService.saveUserAccounts(userList);
        List<UserCsv> userCsvList = userMapper.toCsv(userList);
        userCsvRepository.writeUserCsv(userCsvList);
    }

    public boolean hasUser(String inputLogin) throws IOException {
        List<User> userList = readUsers();
        return userList.stream().anyMatch(element -> inputLogin.equals(element.getLogin()));
    }

    public boolean hasUser(Long inputId) throws IOException {
        List<User> userList = readUsers();
        return userList.stream().anyMatch(element -> inputId.equals(element.getId()));
    }

    public void saveUser(User newUser) throws IOException {
        if (newUser == null) {
            throw new NullPointerException("Не получилось сохранить пользователя");
        }

        List<User> userList = readUsers();
        userList.add(newUser);
        writeUsers(userList);
    }
}
