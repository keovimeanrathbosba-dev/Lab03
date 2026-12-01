package fileio;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class exercise6 {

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

        if (rows.isEmpty()) return;

        question1(rows);
        question2(rows);
        question3(rows);
        question4(rows);
    }
    static void question1(ArrayList<String> rows) {
        int total = rows.size();
        int male = 0;

        for (String r : rows) {
            if (r.split(",")[1].trim().equalsIgnoreCase("male")) male++;
        }
        int female = total - male;

        System.out.println("\n===== Question 1 =====\nTotal candidates: " + total);
        printStats(male, female, total);
    }
    static void question2(ArrayList<String> rows) {
        int total = 0, male = 0;

        for (String r : rows) {
            String[] p = r.split(",");
            if (Double.parseDouble(p[9].trim()) >= 90) {
                total++;
                if (p[1].trim().equalsIgnoreCase("male")) male++;
            }
        }
        int female = total - male;

        System.out.println("\n===== Question 2 =====\nCandidates with average >= 90: " + total);
        if (total > 0) printStats(male, female, total);
    }
    static void question3(ArrayList<String> rows) {
        int math = 0, eng = 0, comp = 0, all = 0;

        for (String r : rows) {
            String[] p = r.split(",");
            int m = Integer.parseInt(p[5].trim());
            int e = Integer.parseInt(p[6].trim());
            int c = Integer.parseInt(p[7].trim());

            if (m >= 85) math++;
            if (e >= 85) eng++;
            if (c >= 85) comp++;
            if (m >= 85 && e >= 85 && c >= 85) all++;
        }
        System.out.printf("\n===== Question 3 =====\nMath >= 85: %d\nEnglish >= 85: %d\nComputer >= 85: %d\nAll 3 >= 85: %d\n", math, eng, comp, all);
    }
    static void question4(ArrayList<String> rows) {
        System.out.println("\n===== Question 4 =====");
        
        for (char g = 'A'; g <= 'E'; g++) {
            String groupName = "group " + g;
            int total = 0, male = 0;

            for (String r : rows) {
                String[] p = r.split(",");
                if (p[2].trim().equalsIgnoreCase(groupName)) {
                    total++;
                    if (p[1].trim().equalsIgnoreCase("male")) male++;
                }
            }
            System.out.println(groupName + ": " + total + " students");
            if (total > 0) printStats(male, total - male, total);
        }
    }
    static void printStats(int male, int female, int total) {
        System.out.printf("   Male: %d (%.2f%%)%n", male, male * 100.0 / total);
        System.out.printf("   Female: %d (%.2f%%)%n", female, female * 100.0 / total);
    }
}