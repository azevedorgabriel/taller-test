package dto;

import java.math.BigDecimal;

public class Payment {
    private String id;
    private BigDecimal amount;
    private String currency;
    private Status status;

    public Payment(String id, BigDecimal amount, String currency, Status status) {
        this.id = id;
        this.amount = amount;
        this.currency = currency;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Status getStatus() {
        return status;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String toString() {
        return "id: " + this.id
                + ", amount: " + this.amount
                + ", currency: " + this.currency
                + ", status: " + this.status;
    }
}