package banking;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

public class FileHandler {

    public static void exportData(ArrayList<Account> accounts) {

        try {
            PrintWriter writer = new PrintWriter(new FileWriter("accounts.txt"));

            for (Account account : accounts) {
                writer.println(account);
                writer.println("---------------------");
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("Export error");
        }
    }
}