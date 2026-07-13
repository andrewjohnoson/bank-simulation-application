package backend.learning.model;

import java.util.List;

public class User {
    private Long id;
    private String login;
    private List<Account> accountList;

    public User(Long id, String login, List<Account> accountList) {
        this.id = id;
        this.login = login;
        this.accountList = accountList;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public List<Account> getAccountList() {
        return accountList;
    }

    public void setAccountList(List<Account> accountList) {
        this.accountList = accountList;
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        for (Account account : accountList) {
            result.append("\t");
            result.append(account.toString());
            result.append("\n");
        }
        return "ID аккаунта - %d, логин - %s".formatted(this.id, this.login) + " список счетов:\n" + result;
    }
}
