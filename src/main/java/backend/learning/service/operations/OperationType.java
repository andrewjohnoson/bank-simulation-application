package backend.learning.service.operations;

public enum OperationType {
    /// Создать пользователя
    USER_CREATE,

    /// Показать всех пользователей
    SHOW_ALL_USERS,

    /// Создать счёт
    ACCOUNT_CREATE,

    /// Закрыть счёт
    ACCOUNT_CLOSE,

    /// Пополнить счёт
    ACCOUNT_DEPOSIT,

    /// Перевести деньги
    ACCOUNT_TRANSFER,

    /// Снять деньги со счёта
    ACCOUNT_WITHDRAW,

    /// Выйти из приложения
    EXIT
}
