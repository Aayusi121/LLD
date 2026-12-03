package AdapterDesignPatterns;

public class PhonePe {
    public static void main(String[] args) {
        BankAPI bankAPI = new YesAPIAdapter();

        String AayusiAccNo = "1234";
        String SushantAccNo = "8817";

        double amount = 100.0;


        bankAPI.sendMoney(AayusiAccNo, SushantAccNo, amount);
    }
}
