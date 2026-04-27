package Bank.Management.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@AllArgsConstructor
public class BusinessCustomerDTO {

    private String id;
    private String email;
    private String customerName;
    private String businessId;

    @Setter
    private double balance;

    @Override
    public String toString() {
        return "Business: " + customerName + " | ID: " + businessId + " | Email: " + email + " | Balance: " + balance;
    }
}