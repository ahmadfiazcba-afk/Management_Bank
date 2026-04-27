package Bank.Management.util;

public class ValidationUtil {

    public static void validateId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("ID cannot be null or empty");
        }
    }

    public static void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
    }

    public static void validateEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be null or empty");
        }

        if (!email.contains("@") || !email.contains(".")) {
            throw new IllegalArgumentException("Invalid email format");
        }
    }

    public static void validateBalance(double balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative");
        }
    }

    public static void validateAmount(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0");
        }
    }

    public static void validateAccountExists(Object account) {
        if (account == null) {
            throw new RuntimeException("Account not found");
        }
    }

    public static void validateSufficientBalance(double balance, double amount) {
        if (amount > balance) {
            throw new RuntimeException("Insufficient balance");
        }
    }

    public static void validatePassword(String password) {
        if (password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("Password cannot be empty");
        }

        if (password.length() < 4) {
            throw new IllegalArgumentException("Password must be at least 4 characters");
        }
    }

    public static void validateAccountType(String type) {
        if (type == null || type.trim().isEmpty()) {
            throw new IllegalArgumentException("Account type cannot be empty");
        }

        if (!type.equalsIgnoreCase("saving") &&
                !type.equalsIgnoreCase("current") &&
                !type.equalsIgnoreCase("business")) {
            throw new IllegalArgumentException("Invalid account type");
        }
    }

    public static void validateLimit(double amount, double limit) {
        if (amount > limit) {
            throw new RuntimeException("Limit exceeded! Max allowed: " + limit);
        }
    }
}