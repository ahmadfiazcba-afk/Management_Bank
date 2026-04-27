package Bank.Management.service;

import Bank.Management.dao.BusinessCustomerDAO;
import Bank.Management.dto.BusinessCustomerDTO;
import Bank.Management.factory.AccountFactory;
import Bank.Management.interfaces.PasswordProtected;

public class BusinessCustomerService extends AbstractCustomerService implements PasswordProtected {

    private BusinessCustomerDAO businessDAO = new BusinessCustomerDAO();
    private BusinessCustomerDTO customer;

    public BusinessCustomerService(String id, String email, String customerName, String businessId, double initialBalance) {
        this.customer = AccountFactory.createBusinessAccount(id, email, customerName, businessId, initialBalance);
    }

    @Override
    public String getId() {
        return customer.getId();
    }

    @Override
    protected double getBalance() {

        BusinessCustomerDTO c = businessDAO.getCustomer(customer.getEmail());

        if (c == null) {
            throw new RuntimeException("Business account not found for email: " + customer.getEmail());
        }

        return c.getBalance();
    }

    @Override
    protected void updateBalance(double newBalance) {

        BusinessCustomerDTO c = businessDAO.getCustomer(customer.getEmail());

        if (c == null) {
            throw new RuntimeException("Cannot update balance. Business account not found: " + customer.getEmail());
        }

        businessDAO.updateBalance(customer.getEmail(), newBalance);
    }

    @Override
    protected void printCustomer() {

        BusinessCustomerDTO c = businessDAO.getCustomer(customer.getEmail());

        if (c != null) {
            System.out.println(c);
        } else {
            System.out.println("Business account not found.");
        }
    }

    @Override
    public void deleteCustomer() {
        businessDAO.deleteCustomer(customer.getEmail());
    }

    @Override
    protected boolean saveCustomer() {
        return businessDAO.addCustomer(customer);
    }
}