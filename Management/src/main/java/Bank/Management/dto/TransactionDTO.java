package Bank.Management.dto;

import java.time.LocalDateTime;

public class TransactionDTO {

    private String fromId;
    private String toId;
    private double amount;
    private String type;
    private String bankName;
    private String routing;
    private LocalDateTime time;

    public TransactionDTO(String fromId, String toId, double amount,
                          String type, String bankName, String routing) {

        this.fromId = fromId;
        this.toId = toId;
        this.amount = amount;
        this.type = type;
        this.bankName = bankName;
        this.routing = routing;
        this.time = LocalDateTime.now();
    }

    public String getFromId() {
        return fromId;
    }

    public String getToId() {
        return toId;
    }

    public double getAmount() {
        return amount;
    }

    public String getType() {
        return type;
    }

    public String getBankName() {
        return bankName;
    }

    public String getRouting() {
        return routing;
    }

    public LocalDateTime getTime() {
        return time;
    }

    @Override
    public String toString() {
        return "\n--- Transaction ---" +
                "\nType: " + type +
                "\nFrom: " + fromId +
                "\nTo: " + toId +
                "\nAmount: " + amount +
                "\nBank: " + bankName +
                "\nRouting: " + routing +
                "\nTime: " + time;
    }
}