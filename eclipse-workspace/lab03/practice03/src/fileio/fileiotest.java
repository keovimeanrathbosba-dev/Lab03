package fileio;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.Random;

public class fileiotest {
	public static void main(String[] args) {
		Random r = new Random();

			try (FileWriter f = new FileWriter("LuckyNumber.csv")) {
			for(int i  = 0; i<500; i++) {
				int n = r.nextInt(0,500);
				f.write(n + "\n");
			}
			
			System.out.println(" DONE ");
			} catch (IOException e) {
				e.printStackTrace();
			}
			try (BufferedReader br = new BufferedReader(new FileReader("LuckyNumber.csv"))) {
				String data = br.readLine();
				System.out.println("First line in file: " + data);
			} catch (IOException e) {
		e.printStackTrace();
	}
  }
}