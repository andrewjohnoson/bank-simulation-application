package backend.learning.service.user;

import backend.learning.model.User;
import backend.learning.service.account.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Component
public class CreateUserWithAccountService {
    private final UserService userService;
    private final AccountService accountService;

    @Autowired
    public CreateUserWithAccountService(UserService userService, AccountService accountService) {
        this.userService = userService;
        this.accountService = accountService;
    }

    public void createUser(String userLogin) throws IOException, NullPointerException {
        User newUser = userService.createUser(userLogin);

        Long newAccountId = Math.abs(ThreadLocalRandom.current().nextLong());

        newUser.setAccountList(new ArrayList<>(List.of(
                accountService.getStartAccount(newAccountId, newUser.getId())
        )));

        userService.saveUser(newUser);

        System.out.println("Пользователь создан.");
        System.out.println(newUser);
    }
}
