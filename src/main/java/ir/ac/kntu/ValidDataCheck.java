package ir.ac.kntu;

import java.util.Map;

public class ValidDataCheck {
    public static boolean isValidName(String name) {
        String regex = "^[a-zA-Z]+$";
        return name.matches(regex);
    }

    public static boolean isValidNumber(String input) {
        String regex = "^\\d+(\\.\\d+)?$";
        return input.matches(regex);
    }

    public static boolean isValidPassword(String password) {
        String pattern = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[!@#$%^&*])[A-Za-z\\d!@#$%^&*]{4,}$";
        return password.matches(pattern);
    }

    public static boolean isAccountNumberValid(String accountNumber, Map<String, BankAccount> bankAccounts) {
        return bankAccounts.containsKey(accountNumber);
    }
}
