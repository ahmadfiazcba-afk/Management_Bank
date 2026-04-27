package Bank.Management.factory;

import Bank.Management.dto.CustomerDTO;
import Bank.Management.dto.BusinessCustomerDTO;

public class AccountFactory {

    public static CustomerDTO createNormalAccount(
            String id,
            String email,
            int accountNumber,
            String accountHolderName,
            double initialBalance,
            String accountType
    ) {
        return new CustomerDTO(id, email, accountNumber, accountHolderName, initialBalance, accountType);
    }

    public static BusinessCustomerDTO createBusinessAccount(
            String id,
            String email,
            String customerName,
            String businessId,
            double initialBalance
    ) {
        return new BusinessCustomerDTO(id, email, customerName, businessId, initialBalance);
    }
}