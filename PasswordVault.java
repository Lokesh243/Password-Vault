import java.io.*;
import java.util.*;
import java.util.Base64;

public class PasswordVault {

    private static final String FILE_NAME = "vault.txt";
    private static HashMap<String, Account> vault = new HashMap<>();

    public static void main(String[] args) {
        loadData();

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== PASSWORD VAULT ===");
            System.out.println("1. Add New Account");
            System.out.println("2. View All Accounts");
            System.out.println("3. Search Account");
            System.out.println("4. Delete Account");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    addAccount(sc);
                    break;
                case 2:
                    viewAccounts();
                    break;
                case 3:
                    searchAccount(sc);
                    break;
                case 4:
                    deleteAccount(sc);
                    break;
                case 5:
                    saveData();
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid option!");
            }
        }
    }

       private static void addAccount(Scanner sc) {
        System.out.print("Enter website/app name: ");
        String website = sc.nextLine();

        System.out.print("Enter username: ");
        String username = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        String encrypted = Base64.getEncoder().encodeToString(password.getBytes());

        Account account = new Account(website, username, encrypted);
        vault.put(website, account);

        saveData();
        System.out.println("Account saved successfully!");
    }

      private static void viewAccounts() {
        if (vault.isEmpty()) {
            System.out.println("No accounts saved.");
            return;
        }

        System.out.println("\n--- Saved Accounts ---");
        for (Account acc : vault.values()) {
            System.out.println("Website: " + acc.getWebsite());
            System.out.println("Username: " + acc.getUsername());
            System.out.println("Encrypted Password: " + acc.getEncryptedPassword());
            System.out.println("----------------------");
        }
    }

      private static void searchAccount(Scanner sc) {
        System.out.print("Enter website to search: ");
        String website = sc.nextLine();

        if (vault.containsKey(website)) {
            Account acc = vault.get(website);
            System.out.println("\nAccount Found:");
            System.out.println("Website: " + acc.getWebsite());
            System.out.println("Username: " + acc.getUsername());

            String decrypted = new String(Base64.getDecoder().decode(acc.getEncryptedPassword()));
            System.out.println("Password (Decrypted): " + decrypted);
        } else {
            System.out.println("No account found!");
        }
    }

      private static void deleteAccount(Scanner sc) {
        System.out.print("Enter website to delete: ");
        String website = sc.nextLine();

        if (vault.remove(website) != null) {
            saveData();
            System.out.println("Account deleted.");
        } else {
            System.out.println("No such account.");
        }
    }

      private static void loadData() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) return;

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;

            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    Account acc = Account.fromString(line);
                    vault.put(acc.getWebsite(), acc);
                }
            }
            br.close();
        } catch (Exception e) {
            System.out.println("Error loading data.");
        }
    }

       private static void saveData() {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME));

            for (Account acc : vault.values()) {
                bw.write(acc.toString());
                bw.newLine();
            }

            bw.close();
        } catch (Exception e) {
            System.out.println("Error saving data.");
        }
    }
}
