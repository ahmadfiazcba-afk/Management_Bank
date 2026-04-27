package Bank.Management.service;

import Bank.Management.dao.CustomerDAO;
import Bank.Management.dto.CustomerDTO;
import Bank.Management.factory.AccountFactory;
import Bank.Management.util.BankConstants;
import Bank.Management.util.ValidationUtil;

public class NormalCustomerService extends AbstractCustomerService {

    private CustomerDAO customerDAO = new CustomerDAO();
    private CustomerDTO customer;


    public NormalCustomerService(String id, String email, int accountNumber,
                                 String accountHolderName, double initialBalance, String accountType) {

        ValidationUtil.validateId(id);
        ValidationUtil.validateEmail(email);
        ValidationUtil.validateName(accountHolderName);
        ValidationUtil.validateBalance(initialBalance);

        this.customer = AccountFactory.createNormalAccount(
                id, email, accountNumber, accountHolderName, initialBalance, accountType
        );
    }

    @Override
    public String getId() {
        return customer.getId();
    }

    @Override
    protected double getBalance() {

        CustomerDTO c = customerDAO.getCustomer(customer.getEmail());

        if (c == null) {
            throw new RuntimeException("Account not found for email: " + customer.getEmail());
        }

        return c.getBalance();
    }

    @Override
    protected void updateBalance(double newBalance) {

        ValidationUtil.validateBalance(newBalance); // ✅ ADD

        CustomerDTO c = customerDAO.getCustomer(customer.getEmail());

        if (c == null) {
            throw new RuntimeException("Cannot update balance. Account not found: " + customer.getEmail());
        }

        customerDAO.updateBalance(customer.getEmail(), newBalance);
    }

    @Override
    protected void printCustomer() {

        CustomerDTO c = customerDAO.getCustomer(customer.getEmail());

        if (c != null) {
            System.out.println(c);
        } else {
            System.out.println("Account not found.");
        }
    }

    @Override
    public void deleteCustomer() {
        customerDAO.deleteCustomer(customer.getEmail());
    }

    @Override
    protected boolean saveCustomer() {
        return customerDAO.addCustomer(customer);
    }

    public void applyMonthlyBonus() {

        double balance = getBalance();

        if (balance > BankConstants.MONTHLY_BONUS_MIN_BALANCE) {

            double bonus = balance * (BankConstants.MONTHLY_BONUS_RATE / 100);
            double newBalance = balance + bonus;

            System.out.println("Bonus Applied: " + bonus + ", New Balance: " + newBalance);
            updateBalance(newBalance);

        } else {
            System.out.println("Balance must be above " + BankConstants.MONTHLY_BONUS_MIN_BALANCE + " for bonus.");
        }
    }

    public void calculateInterest() {

        if (!customer.getAccountType().equalsIgnoreCase("saving")) {
            System.out.println("Interest only for saving accounts.");
            return;
        }

        double interest = getBalance() * (BankConstants.SAVING_INTEREST_RATE / 100);
        System.out.println("Interest: " + interest);
    }
}
