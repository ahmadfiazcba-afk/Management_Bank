package Bank.Management.dto;

public class TPSPAccountDTO {

    private String accountId;
    private String accountName;
    private double balance;


    private String bankName;
    private String address;
    private String routingNumber;


    public TPSPAccountDTO(String accountId, String accountName, double balance,
                          String bankName, String address, String routingNumber) {
        this.accountId = accountId;
        this.accountName = accountName;
        this.balance = balance;
        this.bankName = bankName;
        this.address = address;
        this.routingNumber = routingNumber;
    }


    public String getAccountId() {
        return accountId;
    }

    public String getAccountName() {
        return accountName;
    }

    public double getBalance() {
        return balance;
    }

    public String getBankName() {
        return bankName;
    }

    public String getAddress() {
        return address;
    }

    public String getRoutingNumber() {
        return routingNumber;
    }



    public void setBalance(double balance) {
        this.balance = balance;
    }



    @Override
    public String toString() {
        return "AccountID=" + accountId +
                ", Name=" + accountName +
                ", Balance=" + balance +
                ", Bank=" + bankName +
                ", Address=" + address +
                ", Routing=" + routingNumber;
    }
}