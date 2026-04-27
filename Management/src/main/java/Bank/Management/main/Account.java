package Bank.Management.main;

import Bank.Management.service.*;
import Bank.Management.interfaces.PasswordProtected;
import Bank.Management.dao.CustomerDAO;
import Bank.Management.dao.BusinessCustomerDAO;
import Bank.Management.dto.CustomerDTO;
import Bank.Management.dto.BusinessCustomerDTO;
import Bank.Management.util.ValidationUtil;

import java.util.Scanner;

public class Account {

    private static EasypaisaService easypaisa = new EasypaisaService();
    private static JazzCashService jazzcash = new JazzCashService();
    private static PayoneerService payoneer = new PayoneerService();

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to Bank System");

        while (true) {

            System.out.println("\n--- Main Menu ---");
            System.out.println("1. FI (Financial Institution)");
            System.out.println("2. TPSP (Wallet Services)");
            System.out.println("3. Exit");

            int mainChoice = scanner.nextInt();
            scanner.nextLine();

            switch (mainChoice) {
                case 1:
                    handleFI(scanner);
                    break;
                case 2:
                    handleTPSP(scanner);
                    break;
                case 3:
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void handleFI(Scanner scanner) {

        CustomerDAO customerDAO = new CustomerDAO();
        BusinessCustomerDAO businessDAO = new BusinessCustomerDAO();

        System.out.println("\nSelect Bank:");
        System.out.println("1. Meezan Bank");
        System.out.println("2. MCB Bank");
        System.out.println("3. Allied Bank");

        scanner.nextInt();
        scanner.nextLine();

        while (true) {

            //logging using slf4j
            System.out.println("\n--- FI Menu ---");
            System.out.println("1. Create Account");
            System.out.println("2. Login Existing Account");
            System.out.println("3. Back");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 3) break;

            if (choice == 1) {

                System.out.print("Type (saving/current/business): ");
                String type = scanner.nextLine();
                ValidationUtil.validateAccountType(type);
                BusinessCustomerDTO businessCustomerDTO = null;

                System.out.print("ID: ");
                String id = scanner.nextLine();
                ValidationUtil.validateId(id);

                System.out.print("Email: ");
                String email = scanner.nextLine();
                ValidationUtil.validateEmail(email);

                System.out.print("Name: ");
                String name = scanner.nextLine();
                ValidationUtil.validateName(name);

                System.out.print("Balance: ");
                double balance = scanner.nextDouble();
                scanner.nextLine();
                ValidationUtil.validateBalance(balance);


                AbstractCustomerService service;
                String password = "";

                if (type.equalsIgnoreCase("business")) {

                    System.out.print("Business ID: ");
                    String bId = scanner.nextLine();

                    System.out.print("Password: ");
                    password = scanner.nextLine();
                    ValidationUtil.validatePassword(password);

                    service = new BusinessCustomerService(id, email, name, bId, balance);

                } else {

                    System.out.print("Account Number: ");
                    int accNo = scanner.nextInt();
                    scanner.nextLine();

                    service = new NormalCustomerService(id, email, accNo, name, balance, type);
                }

                if (!service.addCustomer()) {
                    System.out.println("Account already exists!");
                    continue;
                }

                operationsMenu(scanner, service, password);
            }

            else if (choice == 2) {

                System.out.print("Type: ");
                String type = scanner.nextLine();

                System.out.print("Email: ");
                String email = scanner.nextLine();
                ValidationUtil.validateEmail(email);

                AbstractCustomerService service;
                String password = "";

                if (type.equalsIgnoreCase("business")) {

                    BusinessCustomerDTO b = businessDAO.getCustomer(email);
                    if (b == null) {
                        System.out.println("Not found!");
                        continue;
                    }

                    System.out.print("Password: ");
                    password = scanner.nextLine();

                    service = new BusinessCustomerService(
                            b.getId(), b.getEmail(), b.getCustomerName(),
                            b.getBusinessId(), b.getBalance()
                    );

                } else {

                    CustomerDTO c = customerDAO.getCustomer(email);
                    if (c == null) {
                        System.out.println("Not found!");
                        continue;
                    }

                    service = new NormalCustomerService(
                            c.getId(), c.getEmail(), c.getAccountNumber(),
                            c.getAccountHolderName(), c.getBalance(), c.getAccountType()
                    );
                }

                operationsMenu(scanner, service, password);
            }
        }
    }

    private static void handleTPSP(Scanner scanner) {

        while (true) {

            System.out.println("\n--- TPSP Menu ---");
            System.out.println("1. Create Account");
            System.out.println("2. Existing Account");
            System.out.println("3. Back");

            int option = scanner.nextInt();
            scanner.nextLine();

            if (option == 3) return;

            System.out.println("\nSelect TPSP:");
            System.out.println("1. Easypaisa");
            System.out.println("2. JazzCash");
            System.out.println("3. Payoneer");

            int choice = scanner.nextInt();
            scanner.nextLine();

            TPSPService service;

            switch (choice) {
                case 1:
                    service = easypaisa;
                    break;
                case 2:
                    service = jazzcash;
                    break;
                case 3:
                    service = payoneer;
                    break;
                default:
                    System.out.println("Invalid choice");
                    continue;
            }

            if (option == 1) {

                System.out.print("Enter ID: ");
                String id = scanner.nextLine();
                ValidationUtil.validateId(id);

                System.out.print("Enter Name: ");
                String name = scanner.nextLine();
                ValidationUtil.validateName(name);

                System.out.print("Enter Balance: ");
                double bal = scanner.nextDouble();
                scanner.nextLine();
                ValidationUtil.validateBalance(bal);

                System.out.print("Enter Bank Name: ");
                String bank = scanner.nextLine();

                System.out.print("Enter Address: ");
                String address = scanner.nextLine();

                System.out.print("Enter Routing Number: ");
                String routing = scanner.nextLine();

                service.createAccount(id, name, bal, bank, address, routing);
            }

            else if (option == 2) {

                while (true) {

                    System.out.println("\n--- Account Menu ---");
                    System.out.println("1. Credit");
                    System.out.println("2. Debit");
                    System.out.println("3. Show Balance");
                    System.out.println("4. Transaction History");
                    System.out.println("5. Back");

                    int op = scanner.nextInt();
                    scanner.nextLine();

                    if (op == 5) break;

                    if (op == 1 || op == 2) {

                        System.out.print("From ID: ");
                        String fromId = scanner.nextLine();
                        ValidationUtil.validateId(fromId);

                        System.out.print("To ID: ");
                        String toId = scanner.nextLine();
                        ValidationUtil.validateId(toId);

                        System.out.print("Amount: ");
                        double amount = scanner.nextDouble();
                        scanner.nextLine();
                        ValidationUtil.validateAmount(amount);

                        try {
                            if (op == 1) { // CREDIT
                                service.transfer(fromId, toId, amount);
                            } else { // DEBIT (reverse)
                                service.transfer(toId, fromId, amount);
                            }
                        } catch (Exception e) {
                            System.out.println(e.getMessage());
                        }
                    }

                    else if (op == 3) {

                        System.out.print("Enter Account ID: ");
                        String id = scanner.nextLine();
                        ValidationUtil.validateId(id);

                        service.showBalance(id);
                    }

                    else if (op == 4) {

                        System.out.print("Enter Account ID: ");
                        String id = scanner.nextLine();
                        ValidationUtil.validateId(id);

                        TransactionService.printById(id);
                    }
                }
            }
        }
    }

    private static void operationsMenu(Scanner scanner, AbstractCustomerService service, String password) {

        while (true) {

            System.out.println("\n--- Operations ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Show Balance");
            System.out.println("4. Monthly Deposit Bonus");
            System.out.println("5. Calculate Interest Rate");
            System.out.println("6. Delete Account");
            System.out.println("7. View Transactions History");
            System.out.println("8. Back");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (service instanceof PasswordProtected) {
                System.out.print("Password: ");
                String p = scanner.nextLine();
                if (!p.equals(password)) {
                    System.out.println("Wrong password!");
                    continue;
                }
            }

            try {
                switch (choice) {

                    case 1:
                        System.out.print("Amount: ");
                        double dep = scanner.nextDouble();
                        scanner.nextLine();
                        ValidationUtil.validateAmount(dep);
                        service.deposit(dep);
                        break;

                    case 2:
                        System.out.print("Amount: ");
                        double wit = scanner.nextDouble();
                        scanner.nextLine();
                        ValidationUtil.validateAmount(wit);
                        service.withdraw(wit);
                        break;

                    case 3:
                        service.showBalance();
                        break;

                    case 4:
                        if (service instanceof NormalCustomerService) {
                            ((NormalCustomerService) service).applyMonthlyBonus();//type casting
                        }
                        break;

                    case 5:
                        if (service instanceof NormalCustomerService) {
                            ((NormalCustomerService) service).calculateInterest();
                        }
                        break;

                    case 6:
                        service.deleteCustomer();
                        return;

                    case 7:
                        TransactionService.printById(service.getId());
                        break;

                    case 8:
                        return;
                }

            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}