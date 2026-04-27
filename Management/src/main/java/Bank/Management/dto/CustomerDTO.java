package Bank.Management.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@AllArgsConstructor
public class CustomerDTO {

    private String id;
    private String email;
    private int accountNumber;
    private String accountHolderName;

    @Setter
    private double balance;

    private String accountType;

    @Override
    public String toString() {
        return "Account#" + accountNumber + " | " + accountHolderName + " | Type: " + accountType + " | Email: " + email + " | Balance: " + balance;
    }
}