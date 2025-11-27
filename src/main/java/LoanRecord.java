public class LoanRecord {
    private final String customerName;
    private final int productType;
    private final double loanAmount;


    public LoanRecord(String customerName, int productType, double loanAmount) {
        this.customerName = customerName;
        this.productType = productType;
        this.loanAmount = loanAmount;
    }

//    Getters and helper functions

    public String getCustomerName() {
        return customerName;
    }

    public int getProductType() {
        return productType;
    }

    public double getLoanAmount() {
        return loanAmount;
    }

    public boolean needsReview() {
        return loanAmount > 700.0;
    }

    public boolean isRejected() {
        return loanAmount < 400.0;
    }
}
