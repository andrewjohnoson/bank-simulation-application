package backend.learning.model;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"id", "userId", "moneyAmount", "status"})
public class Account {
    private Long id;
    private Long userId;
    private Integer moneyAmount;
    private String status;

    public Account() {}

    public Account(Long id, Long userId, Integer moneyAmount, String status) {
        this.id = id;
        this.userId = userId;
        this.moneyAmount = moneyAmount;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Integer getMoneyAmount() {
        return moneyAmount;
    }

    public void setMoneyAmount(Integer moneyAmount) {
        this.moneyAmount = moneyAmount;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void addMoney(Integer money) {
        this.moneyAmount += money;
    }

    public void withdrawMoney(Integer money) {
        this.moneyAmount -= money;
    }

    @Override
    public String toString() {
        return "Счёт номер %d пренадлежит пользователю %d. Хранится %d денег. Статус - %s."
                .formatted(id, userId, moneyAmount, status);
    }
}
