package backend.learning.service.user;

import backend.learning.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class UserService {
    private final UserDataService userDataService;

    @Autowired
    public UserService(
            UserDataService userDataService
    ) {
        this.userDataService = userDataService;
    }

    public void printUsers() {
        try {
            List<User> userList = userDataService.readUsers();
            if (userList.isEmpty()) {
                System.out.println("Пользователи отсутствуют.");
            } else {
                userList.forEach(System.out::println);
            }
        } catch (IOException e) {
            System.out.println("Не удалось прочитать данные.");
        }
    }

    public User createUser(String inputLogin)
            throws IllegalArgumentException, IOException {
        if (inputLogin == null || inputLogin.length() <= 2) {
            throw new IllegalArgumentException("Введённый лоигн невалидный.");
        }

        if (userDataService.hasUser(inputLogin)) {
            throw new IllegalArgumentException("Невозможно создать пользователя с таким логином.");
        }

        Long newUserId = Math.abs(ThreadLocalRandom.current().nextLong());

        return new User(newUserId, inputLogin, null);
    }

    public void saveUser(User user) throws IOException, NullPointerException {
        userDataService.saveUser(user);
    }
}
