
import java.sql.*;
import java.util.Scanner;

public class BankAccountManagement {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/bank_db";
        String username = "root";
        String password = "root";

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database Connected!");

            while (true) {
                System.out.println("\n1. Create Account");
                System.out.println("2. Display All Accounts");
                System.out.println("3. Search Account");
                System.out.println("4. Deposit Money");
                System.out.println("5. Withdraw Money");
                System.out.println("6. Exit");

                System.out.print("Enter choice: ");
                int choice = sc.nextInt();

                if (choice == 1) {
                    System.out.print("Enter Account ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();
                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Account Type: ");
                    String type = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();

                    if (balance < 0) {
                        System.out.println("Invalid balance!");
                        continue;
                    }

                    String q = "INSERT INTO bank_accounts VALUES (?, ?, ?, ?)";
                    PreparedStatement ps = con.prepareStatement(q);

                    ps.setInt(1, id);
                    ps.setString(2, name);
                    ps.setString(3, type);
                    ps.setDouble(4, balance);

                    ps.executeUpdate();
                    System.out.println("Account Created Successfully!");
                }

                else if (choice == 2) {
                    String q = "SELECT * FROM bank_accounts";
                    PreparedStatement ps = con.prepareStatement(q);
                    ResultSet rs = ps.executeQuery();

                    while (rs.next()) {
                        System.out.println(
                            rs.getInt("account_id") + " " +
                            rs.getString("customer_name") + " " +
                            rs.getString("account_type") + " " +
                            rs.getDouble("balance")
                        );
                    }
                }

                else if (choice == 3) {
                    System.out.print("Enter Account ID: ");
                    int id = sc.nextInt();

                    String q = "SELECT * FROM bank_accounts WHERE account_id = ?";
                    PreparedStatement ps = con.prepareStatement(q);
                    ps.setInt(1, id);

                    ResultSet rs = ps.executeQuery();

                    if (rs.next()) {
                        System.out.println("Account ID: " + rs.getInt("account_id"));
                        System.out.println("Customer Name: " + rs.getString("customer_name"));
                        System.out.println("Account Type: " + rs.getString("account_type"));
                        System.out.println("Balance: " + rs.getDouble("balance"));
                    } else {
                        System.out.println("Account Not Found!");
                    }
                }

                else if (choice == 4 || choice == 5) {
                    System.out.print("Enter Account ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Amount: ");
                    double amount = sc.nextDouble();

                    if (amount <= 0) {
                        System.out.println("Enter a valid amount!");
                        continue;
                    }

                    String q = "SELECT balance FROM bank_accounts WHERE account_id = ?";
                    PreparedStatement ps = con.prepareStatement(q);
                    ps.setInt(1, id);

                    ResultSet rs = ps.executeQuery();

                    if (rs.next()) {
                        double balance = rs.getDouble("balance");

                        if (choice == 4) {
                            balance += amount;
                        } else {
                            if (amount > balance) {
                                System.out.println("Insufficient Balance!");
                                continue;
                            }
                            balance -= amount;
                        }

                        String update = "UPDATE bank_accounts SET balance = ? WHERE account_id = ?";
                        PreparedStatement ps2 = con.prepareStatement(update);

                        ps2.setDouble(1, balance);
                        ps2.setInt(2, id);
                        ps2.executeUpdate();

                        System.out.println("Transaction Successful!");
                        System.out.println("Updated Balance: " + balance);
                    } else {
                        System.out.println("Account Not Found!");
                    }
                }

                else if (choice == 6) {
                    System.out.println("Thank You!");
                    break;
                }

                else {
                    System.out.println("Invalid Choice!");
                }
            }

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
