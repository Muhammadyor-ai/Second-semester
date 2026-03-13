public class Account {
    private String id;
    private String password;
    private AccountStatus status;
    public Account(String id, String password, AccountStatus status) {
        this.id = id;
        this.password = password;
        this.status = status;
    }
    public void setStatus(AccountStatus status) {this.status = status;}
    public boolean resetPassword(String newPassword) {
        password = newPassword;
        return true;
    }
}
