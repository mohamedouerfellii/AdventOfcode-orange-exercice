import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Puzzle {

    public int testSafety(String fileName) {
        File file = new File(fileName);
        int nbrSafe = 0;

        try (Scanner reader = new Scanner(file)) {
            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                String[] levels = line.trim().split("\\s+");
                Integer[] report = new Integer[levels.length];
                for (int i = 0; i < levels.length; i++) {
                    report[i] = Integer.parseInt(levels[i]);
                }
                if (isSafe(report, line)) nbrSafe++;
            }
        } catch (FileNotFoundException e) {
            System.out.println("An error occured : " + e.getMessage());
        }

        return nbrSafe;
    }

    private boolean isSafe(Integer[] report, String line) {
        if (report.length < 2) return true;

        int monotonicity = 0; // 0 -> unknown, 1 -> increasing , -1 -> decreasing
        for (int i = 0; i < report.length - 1; i++) {
            int diff = report[i + 1] - report[i];
            if (diff == 0) {
                System.out.println("- " +line+ " : Unsafe because " + report[i] + " equal to " + report[i + 1]);
                return false;
            }
            int step = Math.abs(diff);
            int sign = diff > 0 ? 1 : -1;
            if (step < 1 || step > 3) {
                if (sign == 1)
                    System.out.println("- " +line+ " : Unsafe because " + report[i] + " " + report[i + 1] + " is an increase of " + step);
                else
                    System.out.println("- " +line+ " : Unsafe because " + report[i] + " " + report[i + 1] + " is a decrease of " + step);
                return false;
            }

            if (monotonicity == 0) monotonicity = sign;
            else if (monotonicity != sign) {
                if (monotonicity == 1)
                    System.out.println("- " +line+ " : Unsafe because " + report[i - 1] + " " + report[i] + " is increasing but " + report[i] + " " + report[i + 1] + " is decreasing.");
                else
                    System.out.println("- " +line+ " : Unsafe because " + report[i - 1] + " " + report[i] + " is decreasing but " + report[i] + " " + report[i + 1] + " is increasing.");
                return false;
            }
        }
        if (monotonicity == 1)
            System.out.println("- " +line+ " : Safe because the levels are all increasing by 1, 2, or 3.");
        else System.out.println("- " +line+ " : Safe because the levels are all decreasing by 1, 2, or 3.");
        return true;
    }
}