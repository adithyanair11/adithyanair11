import java.util.*;

public class LoanProcessor {

    public List<LoanRecord> parseInput(List<String> lines) {
        List<LoanRecord> records = new ArrayList<>();

        for (String line : lines) {
            String[] parts = line.split(",");

            if (parts.length != 3) continue;

            String name = parts[0].trim();

            int product = Integer.parseInt(parts[1].trim());

            String amountStr = parts[2].replace("$", "").trim();

            double amount = Double.parseDouble(amountStr);

            records.add(new LoanRecord(name, product, amount));
        }
        return records;
    }

    public List<LoanRecord> filterAccepted(List<LoanRecord> records) {
        List<LoanRecord> accepted = new ArrayList<>();

        for (LoanRecord record : records) {
            if (!record.isRejected()) {
                accepted.add(record);
            }
        }

        return accepted;
    }

    public List<String> getRejectedCustomers(List<LoanRecord> records) {
        List<String> rejected = new ArrayList<>();

        for (LoanRecord record : records) {
            if (record.isRejected()) {
                rejected.add(record.getCustomerName());
            }
        }

        return rejected;
    }

    public Map<Integer, Double> computeAveragesByProduct(List<LoanRecord> accepted) {
        Map<Integer, List<Double>> grouped = new HashMap<>();

        // Group loan amounts by product type
        for (LoanRecord record : accepted) {
            int productType = record.getProductType();
            double amount = record.getLoanAmount();

            if (!grouped.containsKey(productType)) {
                grouped.put(productType, new ArrayList<>());
            }

            grouped.get(productType).add(amount);
        }

        // Compute averages
        Map<Integer, Double> averages = new HashMap<>();

        for (Map.Entry<Integer, List<Double>> entry : grouped.entrySet()) {
            int productType = entry.getKey();
            List<Double> loanValues = entry.getValue();

            double sum = 0;
            for (double v : loanValues) {
                sum += v;
            }

            double avg = loanValues.size() > 0 ? sum / loanValues.size() : 0;

            averages.put(productType, (double) Math.round(avg));
        }

        return averages;
    }
}
