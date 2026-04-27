package Bank.Management.service;

import Bank.Management.dto.TransactionDTO;

import java.util.ArrayList;
import java.util.List;

public class TransactionService {

    private static List<TransactionDTO> transactions = new ArrayList<>();

    public static void addTransaction(TransactionDTO t) {
        transactions.add(t);
    }

    public static void printAll() {

        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }

        for (TransactionDTO t : transactions) {
            System.out.println(t);
        }
    }

    public static void printById(String id) {

        boolean found = false;

        for (TransactionDTO t : transactions) {

            if (t.getFromId().equals(id) || t.getToId().equals(id)) {
                System.out.println(t);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No transactions found for this account.");
        }
    }
}