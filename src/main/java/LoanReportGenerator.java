import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class LoanReportGenerator {

    public String generateReport(
            List<LoanRecord> accepted,
            Map<Integer, Double> averages,
            List<String> rejected
    ) {
        List<String> lines = new ArrayList<>();

        lines.add("Accepted Offers:");
        for (LoanRecord r : accepted) {
            String line = "  " + r.getCustomerName()
                    + ": $" + String.format("%.2f", r.getLoanAmount())
                    + (r.needsReview() ? "*" : "");
            lines.add(line);
        }

        lines.add("");
        lines.add("Average offer amount:");
        for (Map.Entry<Integer, Double> entry : averages.entrySet()) {
            String line = "  Product " + entry.getKey()
                    + ": $" + String.format("%.0f", entry.getValue());
            lines.add(line);
        }

        lines.add("");
        lines.add("Rejected Customers:");
        for (String name : rejected) {
            lines.add("  " + name);
        }

        // join manually
        String result = "";
        for (int i = 0; i < lines.size(); i++) {
            result += lines.get(i);
            if (i < lines.size() - 1) {
                result += "\n";
            }
        }

        return result;
    }
}
