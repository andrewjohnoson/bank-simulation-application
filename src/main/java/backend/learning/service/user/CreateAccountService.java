package backend.learning.service.user;

import backend.learning.model.Account;
import backend.learning.service.account.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class CreateAccountService {
    private final UserDataService userDataService;
    private final AccountService accountService;

    @Autowired
    public CreateAccountService(
            UserDataService userDataService,
            AccountService accountService
    ) {
        this.userDataService = userDataService;
        this.accountService = accountService;
    }

    public void createAccount(Long userId) throws IOException {
        if (!userDataService.hasUser(userId)) {
            throw new IllegalArgumentException("Пользователя с таким ID не существует.");
        }

        try {
            Account newAccount = accountService.createAccount(userId);
            System.out.println("Счёт создан.");
            System.out.println(newAccount);
        } catch (IOException e) {
            System.out.println("Не удалось создать счёт.");
        }
    }
}
