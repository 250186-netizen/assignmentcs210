package airline;

import airline.Enums.AccountStatus;

public class Account {
    private final String id;
    private String password;
    private AccountStatus status;

    public Account(String id, String password, AccountStatus status) {
        this.id = id;
        this.password = password;
        this.status = status;
    }

    public boolean resetPassword(String newPassword) {
        if (status != AccountStatus.ACTIVE || newPassword == null || newPassword.isBlank()) {
            return false;
        }
        this.password = newPassword;
        return true;
    }

    public String getId() {
        return id;
    }

    public AccountStatus getStatus() {
        return status;
    }

    public void setStatus(AccountStatus status) {
        this.status = status;
    }
}
