package com.kce.wallet.main;
import com.kce.wallet.model.*;
import com.kce.wallet.service.WalletService;
import com.kce.wallet.exception.*;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        WalletService service = new WalletService();
        Map<String, User> users = new HashMap<>();
        Map<String, Wallet> wallets = new HashMap<>();

        while (true) {
            System.out.println("\n=== Digital Wallet Menu ===");
            System.out.println("1. Add User");
            System.out.println("2. Create Wallet");
            System.out.println("3. Top-up");
            System.out.println("4. Transfer");
            System.out.println("5. Pay Merchant");
            System.out.println("6. Refund");
            System.out.println("7. View Statement");
            System.out.println("8. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter User ID: ");
                        String userId = sc.nextLine();
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();
                        users.put(userId, new User(userId, name));
                        System.out.println("User created!");
                        break;

                    case 2:
                        System.out.print("Enter existing User ID: ");
                        userId = sc.nextLine();
                        if (!users.containsKey(userId)) {
                            System.out.println("User not found!");
                            break;
                        }
                        Wallet wallet = service.createWallet(users.get(userId));
                        wallets.put(wallet.getWalletId(), wallet);
                        System.out.println("Wallet created! ID: " + wallet.getWalletId());
                        break;

                    case 3:
                        System.out.print("Enter Wallet ID: ");
                        String wId = sc.nextLine();
                        if (!wallets.containsKey(wId)) {
                            System.out.println("Wallet not found!");
                            break;
                        }
                        System.out.print("Enter amount: ");
                        double amt = sc.nextDouble();
                        service.topUp(wallets.get(wId), amt);
                        System.out.println("Top-up successful!");
                        break;

                    case 4:
                        System.out.print("Enter Source Wallet ID: ");
                        String src = sc.nextLine();
                        System.out.print("Enter Destination Wallet ID: ");
                        String dest = sc.nextLine();
                        System.out.print("Enter amount: ");
                        amt = sc.nextDouble();
                        service.transfer(wallets.get(src), wallets.get(dest), amt);
                        System.out.println("Transfer successful!");
                        break;

                    case 5:
                        System.out.print("Enter Wallet ID: ");
                        wId = sc.nextLine();
                        System.out.print("Enter amount: ");
                        amt = sc.nextDouble();
                        service.payMerchant(wallets.get(wId), amt);
                        System.out.println("Payment done!");
                        break;

                    case 6:
                        System.out.print("Enter Wallet ID: ");
                        wId = sc.nextLine();
                        System.out.print("Enter amount: ");
                        amt = sc.nextDouble();
                        service.refund(wallets.get(wId), amt);
                        System.out.println("Refund credited!");
                        break;

                    case 7:
                        System.out.print("Enter Wallet ID: ");
                        wId = sc.nextLine();
                        List<StatementEntry> entries = service.getStatement(wallets.get(wId));
                        for (StatementEntry e : entries) {
                            System.out.println(e);
                        }
                        break;

                    case 8:
                        System.out.println("Exiting... Thank you!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid option!");
                }
            } catch (InsufficientBalanceException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
