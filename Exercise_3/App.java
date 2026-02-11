import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.NoSuchElementException;
import java.util.Scanner;

class LowGradeException extends Exception {
    public LowGradeException(String message) {
        super(message);
    }
}

class App {

    public void handleException(Exception e) {
        System.out.println("An exception occurred: " + e.getMessage());
    }

    public double computeAverage(int s1, int s2, int s3) throws LowGradeException {
        double avg = (s1 + s2 + s3) / 3.0;
        if (avg < 60.0) {
            throw new LowGradeException("Average below 60");
        }
        return avg;
    }

    public static void main(String[] args) {
        App app = new App();

        try (Scanner fileScanner = new Scanner(new File("students.txt"));
             PrintWriter out = new PrintWriter("grades_report.txt")) {

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine().trim();
                if (line.isEmpty()) continue;

                try (Scanner lineScanner = new Scanner(line)) {
                    String name = lineScanner.next();
                    String t1 = lineScanner.next();
                    String t2 = lineScanner.next();
                    String t3 = lineScanner.next();

                    int s1 = Integer.parseInt(t1);
                    int s2 = Integer.parseInt(t2);
                    int s3 = Integer.parseInt(t3);

                    try {
                        double avg = app.computeAverage(s1, s2, s3);
                        out.println("Student: " + name + " | Average: " + String.format("%.2f", avg));
                    } catch (LowGradeException e) {
                        double avg = (s1 + s2 + s3) / 3.0;
                        out.println("Student: " + name + " | Average: " + String.format("%.2f", avg) + " | Warning");
                    }
                } catch (NumberFormatException | NoSuchElementException e) {
                    System.out.println("Warning: Skipping invalid line -> " + line);
                }
            }

        } catch (FileNotFoundException e) {
            app.handleException(e);
        } finally {
            System.out.println("Processing Complete");
        }
    }
}
