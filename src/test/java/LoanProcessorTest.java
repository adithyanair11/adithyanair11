import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class LoanProcessorTest {

    @Test
    public void testParsingAndFiltering() {
        LoanProcessor processor = new LoanProcessor();

        // Sample input matching the assignment
        List<String> lines = List.of(
                "John,1,399",
                "Paul,1,650",
                "Ringo,1,750.42",
                "George,0,740.25",
                "Susie,1,800.0",
                "Mary,0,425.50",
                "Susie,1,$350.01",
                "Jesse,0,123.45",
                "Alicia,1,415.50",
                "Richard,1,$500",
                "Steven,0,$550.0",
                "Robert,1,325"
        );

        // Parse input
        List<LoanRecord> records = processor.parseInput(lines);
        assertEquals(12, records.size());

        // Filter accepted loans
        List<LoanRecord> accepted = processor.filterAccepted(records);
        assertEquals(8, accepted.size());

        // Check a few accepted customers
        assertTrue(accepted.stream().anyMatch(r -> r.getCustomerName().equals("Paul")));
        assertTrue(accepted.stream().anyMatch(r -> r.getCustomerName().equals("Ringo")));
        assertTrue(accepted.stream().anyMatch(r -> r.getCustomerName().equals("George")));

        // Check rejected customers
        List<String> rejected = processor.getRejectedCustomers(records);
        assertEquals(4, rejected.size());
        assertTrue(rejected.contains("John"));
        assertTrue(rejected.contains("Susie"));
        assertTrue(rejected.contains("Jesse"));
        assertTrue(rejected.contains("Robert"));
    }

    @Test
    public void testAverages() {
        LoanProcessor processor = new LoanProcessor();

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

        Map<Integer, Double> averages = processor.computeAveragesByProduct(accepted);

        // Expected averages rounded to nearest dollar
        assertEquals(572.0, averages.get(0)); // Product 0
        assertEquals(623.0, averages.get(1)); // Product 1
    }
}
