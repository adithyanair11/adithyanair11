import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        List<String> lines = new ArrayList<>();

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                lines.add(line);
            }
        }

        LoanProcessor processor = new LoanProcessor();
        LoanReportGenerator generator = new LoanReportGenerator();

        List<LoanRecord> records = processor.parseInput(lines);
        List<LoanRecord> accepted = processor.filterAccepted(records);
        List<String> rejected = processor.getRejectedCustomers(records);
        Map<Integer, Double> averages = processor.computeAveragesByProduct(accepted);

        String report = generator.generateReport(accepted, averages, rejected);
        System.out.println(report);
    }
}
