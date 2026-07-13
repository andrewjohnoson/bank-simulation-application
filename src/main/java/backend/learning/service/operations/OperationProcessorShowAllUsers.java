package backend.learning.service.operations;

import backend.learning.service.user.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(2)
public class OperationProcessorShowAllUsers implements OperationProcessor {

    private final UserService userService;

    @Autowired
    public OperationProcessorShowAllUsers(UserService userService) {
        this.userService = userService;
    }

    @Override
    public void process() {
        userService.printUsers();
    }

    @Override
    public OperationType getOperationType() {
        return OperationType.SHOW_ALL_USERS;
    }
}
