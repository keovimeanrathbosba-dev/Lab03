package fileio;

import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

public class exercise2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of files: ");
        int n = sc.nextInt();

        String folderName = "Ex2LuckyNumber";
        File folder = new File(folderName);
        if (!folder.exists() && !folder.mkdirs()) {
            System.out.println("Failed to create folder: " + folderName);
            sc.close();
            return;
        }
        Random r = new Random();
        for (int i = 1; i <= n; i++) {
            File f = new File(folder, "file" + i + ".csv");
            try (FileWriter fw = new FileWriter(f)) {
                if (f.createNewFile()) {
                    System.out.println("created: " + f.getName());
                }

                for (int k = 1; k <= n; k++) {
                    int luckyNumber = r.nextInt(100) + 1;
                    fw.write(luckyNumber + (k == n ? "" : ","));
                }
                fw.close();

                FileReader fr = new FileReader(f);
                BufferedReader br = new BufferedReader(fr);
                String data;
                for (int k = 1; k < n; k++) {
                    data = br.readLine();
                    System.out.println(data);
                }
                br.close();

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Good Bye!");
        sc.close();
    }
}