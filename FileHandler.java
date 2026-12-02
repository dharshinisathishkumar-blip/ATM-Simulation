
import java.io.*;
import java.util.ArrayList;

public class FileHandler {

    public static double loadBalance() {
        try {
            File file = new File("data/account.txt");

            if (file.exists()) {
                BufferedReader reader = new BufferedReader(
                    new FileReader(file)
                );

                double balance = Double.parseDouble(reader.readLine());
                reader.close();

                return balance;
            }

        } catch (Exception e) {
            System.out.println("Error loading balance.");
        }

        return 5000;
    }

    public static void saveBalance(double balance) {
        try {
            new File("data").mkdirs();

            BufferedWriter writer = new BufferedWriter(
                new FileWriter("data/account.txt")
            );

            writer.write(String.valueOf(balance));
            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving balance.");
        }
    }

    public static void saveTransaction(String transaction) {
        try {
            new File("data").mkdirs();

            BufferedWriter writer = new BufferedWriter(
                new FileWriter("data/transactions.txt", true)
            );

            writer.write(transaction);
            writer.newLine();
            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving transaction.");
        }
    }

    public static ArrayList<String> loadTransactions() {
        ArrayList<String> list = new ArrayList<>();

        try {
            File file = new File("data/transactions.txt");

            if (file.exists()) {
                BufferedReader reader = new BufferedReader(
                    new FileReader(file)
                );

                String line;

                while ((line = reader.readLine()) != null) {
                    list.add(line);
                }

                reader.close();
            }

        } catch (IOException e) {
            System.out.println("Error loading transactions.");
        }

        return list;
    }
}
