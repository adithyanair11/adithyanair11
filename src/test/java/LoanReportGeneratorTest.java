import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class LoanReportGeneratorTest {

    @Test
    public void testReportGenerationFlexible() {
        LoanReportGenerator generator = new LoanReportGenerator();

        // Accepted loans (sample input)
        List<LoanRecord> accepted = List.of(
                new LoanRecord("Paul", 1, 650),
                new LoanRecord("Ringo", 1, 750.42),
                new LoanRecord("George", 0, 740.25),
                new LoanRecord("Susie", 1, 800.0),
                new LoanRecord("Mary", 0, 425.50),
                new LoanRecord("Alicia", 1, 415.50),
                new LoanRecord("Richard", 1, 500),
                new LoanRecord("Steven", 0, 550.0)
        );

        // Rejected customers
        List<String> rejected = List.of("John", "Susie", "Jesse", "Robert");

        // Averages (rounded)
        Map<Integer, Double> averages = Map.of(
                0, 572.0,
                1, 623.0
        );

        // Generate report
        String report = generator.generateReport(accepted, averages, rejected);

        // Tests Accepted Loans
        for (LoanRecord r : accepted) {
            String line = r.getCustomerName() + ": $" + String.format("%.2f", r.getLoanAmount());
            if (r.needsReview()) line += "*";
            assertTrue(report.contains(line), "Missing accepted loan line: " + line);
        }

        // Tests Average Section
        for (Map.Entry<Integer, Double> entry : averages.entrySet()) {
            String line = "Product " + entry.getKey() + ": $" + String.format("%.0f", entry.getValue());
            assertTrue(report.contains(line), "Missing average line: " + line);
        }

        // Tests Rejected Customers
        for (String name : rejected) {
            assertTrue(report.contains(name), "Missing rejected customer: " + name);
        }
    }
}
