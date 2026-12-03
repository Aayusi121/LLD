package AdapterDesignPatterns;

public interface BankAPI {

    double getBalance(String accountNumber);

    boolean sendMoney(String fromAcc, String toAcc, double amount);
}
