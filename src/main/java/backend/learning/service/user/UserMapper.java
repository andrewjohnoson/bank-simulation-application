package backend.learning.service.user;

import backend.learning.model.Account;
import backend.learning.model.User;
import backend.learning.model.UserCsv;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class UserMapper {
    public List<UserCsv> toCsv(List<User> userList) {
        return userList.stream().map(element -> new UserCsv(element.getId(), element.getLogin())).toList();
    }

    public List<User> fromCSV(List<UserCsv> userCsvList, List<Account> accountList) throws IOException {
        List<User> userList = userCsvList.stream()
                .map(e ->
                    new User(e.getId(), e.getLogin(), new ArrayList<>()))
                .collect(Collectors.toCollection(ArrayList::new));
        Map<Long, User> idToUser = userList.stream().collect(Collectors.toMap(User::getId, Function.identity()));

        accountList.forEach(element -> {
                User user = idToUser.get(element.getUserId());
                if (user != null) {
                    user.getAccountList().add(element);
                }
            }
        );

        return userList;
    }
}
