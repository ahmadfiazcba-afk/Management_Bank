package Bank.Management.service;

import Bank.Management.cache.AccountCache;
import Bank.Management.dto.TPSPAccountDTO;
import Bank.Management.dto.TransactionDTO;
import Bank.Management.util.BankConstants;
import Bank.Management.util.ValidationUtil;

import java.util.HashMap;
import java.util.Map;

public abstract class TPSPService {

    private Map<String, TPSPAccountDTO> accounts = new HashMap<>();
    private AccountCache<TPSPAccountDTO> cache = new AccountCache<>();

    public void createAccount(String id, String name, double balance,
                              String bankName, String address, String routing) {

        ValidationUtil.validateId(id);
        ValidationUtil.validateName(name);
        ValidationUtil.validateBalance(balance);

        if (accounts.containsKey(id)) {
            System.out.println("Account already exists!");
            return;
        }

        ValidationUtil.validateLimit(balance, BankConstants.TPSP_MAX_LIMIT);

        TPSPAccountDTO acc = new TPSPAccountDTO(
                id,
                name,
                balance,
                bankName,
                address,
                routing
        );

        accounts.put(id, acc);
        cache.put(id, acc);

        System.out.println("Account created successfully!");
    }

    public TPSPAccountDTO getAccount(String id) {

        ValidationUtil.validateId(id);

        TPSPAccountDTO cached = cache.get(id);
        if (cached != null) return cached;

        TPSPAccountDTO acc = accounts.get(id);
        if (acc != null) cache.put(id, acc);

        return acc;
    }

    public void showBalance(String id) {

        TPSPAccountDTO acc = getAccount(id);

        if (acc == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.println(acc);
    }

    public void transfer(String fromId, String toId, double amount) {

        ValidationUtil.validateId(fromId);
        ValidationUtil.validateId(toId);
        ValidationUtil.validateAmount(amount);

        TPSPAccountDTO from = getAccount(fromId);
        TPSPAccountDTO to = getAccount(toId);

        if (from == null || to == null) {
            System.out.println("Invalid account(s)");
            return;
        }

        ValidationUtil.validateSufficientBalance(from.getBalance(), amount);

        if (to.getBalance() + amount > BankConstants.TPSP_MAX_LIMIT) {
            throw new RuntimeException("Receiver limit exceeded!");
        }

        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);

        cache.update(fromId, from);
        cache.update(toId, to);

        System.out.println("Transfer successful!");
        System.out.println("From ID: " + fromId + " → To ID: " + toId);
        System.out.println("Amount: " + amount);

        System.out.println("\nUpdated Balances:");
        System.out.println(from);
        System.out.println(to);

        TransactionDTO transaction = new TransactionDTO(
                fromId,
                toId,
                amount,
                "TPSP TRANSFER",
                from.getBankName(),
                from.getRoutingNumber()
        );

        TransactionService.addTransaction(transaction);
    }

    public void printAll() {
        for (TPSPAccountDTO acc : accounts.values()) {
            System.out.println(acc);
        }
    }
}