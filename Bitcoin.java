public class Bitcoin {

    private final String transactionId;

    public Bitcoin() {
        this.transactionId = "TXN" + System.currentTimeMillis();
    }

    public String getTransactionId() {
        return transactionId;
    }
}