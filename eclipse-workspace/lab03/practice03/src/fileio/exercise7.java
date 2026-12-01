package fileio;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class exercise7 {
    public static void main(String[] args) {
        ArrayList<String> rows = new ArrayList<>();
     
        try (BufferedReader reader = new BufferedReader(new FileReader("CandidatePerformanceTest.csv"))) {
            String line;
            int lineNum = 0;
            while ((line = reader.readLine()) != null) {
                if (++lineNum > 3 && !line.isBlank()) {
                    rows.add(line);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        if (rows.isEmpty()) {
            System.out.println("Error: No data found or file path is incorrect.");
            return;
        }
        processAndWriteGroups(rows);
    }
  
    static void processAndWriteGroups(ArrayList<String> rows) {
        String[] groups = {"group A", "group B", "group C", "group D"};

        System.out.println("=========================================");
        System.out.println(" LAB 04 - EXERCISE 7: GROUP ANALYSIS");
        System.out.println("=========================================\n");

        for (String g : groups) {
            int total = 0;
            int male = 0;
            int female = 0;
            String fileName = g.replace(" ", "") + ".csv";
            
            ArrayList<String> groupRows = new ArrayList<>();

            // Filter rows for the current group
            for (String row : rows) {
                String[] p = row.split(",");
                if (p.length > 2 && p[2].trim().equalsIgnoreCase(g)) {
                    total++;
                    if (p.length > 1 && p[1].trim().equalsIgnoreCase("male")) {
                        male++;
                    } else {
                        female++;
                    }
                    groupRows.add(row);
                }
            }
            double malePct = total == 0 ? 0.0 : (male * 100.0) / total;
            double femalePct = total == 0 ? 0.0 : (female * 100.0) / total;

            System.out.println("Group: " + g.toUpperCase());
            System.out.println("  - Total Students: " + total);
            System.out.printf("  - Male Candidates:   %d (%.2f%%)%n", male, malePct);
            System.out.printf("  - Female Candidates: %d (%.2f%%)%n", female, femalePct);
            System.out.println("-----------------------------------------");

            try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
                for (String studentRow : groupRows) {
                    writer.write(studentRow);
                    writer.newLine();
                }
                writer.newLine();
                writer.write("--- SUMMARY ---\n");
                writer.write("Total Students," + total + "\n");
                writer.write(String.format("Male,%d,%.2f%%\n", male, malePct));
                writer.write(String.format("Female,%d,%.2f%%\n", female, femalePct));

            } catch (IOException e) {
                System.out.println("Error writing file for " + g);
                e.printStackTrace();
            }
        }
        System.out.println("\nAll group files (groupA.csv - groupD.csv) created successfully!");
    }
}