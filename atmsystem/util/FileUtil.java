package util;

import model.Account;
import java.io.*;

public class FileUtil {

    private static final String FILE_NAME = "account.txt";

    public static Account loadAccount() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line = br.readLine();
            if (line != null) {
                String[] data = line.split(",");
                return new Account(
                        Integer.parseInt(data[0]),
                        Double.parseDouble(data[1])
                );
            }
        } catch (IOException e) {
            System.out.println("No existing account found");
        }
        return new Account(1001, 1000); // default account
    }

    public static void saveAccount(Account account) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            bw.write(account.toString());
        } catch (IOException e) {
            System.out.println("Error saving account");
        }
    }
}
