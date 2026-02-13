import dto.Payment;
import dto.Status;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class PaymentProcessor {
    List<Payment> payments = new ArrayList<>();

    public PaymentProcessor() {
    }

    public void addPayment(Payment payment) {
        payments.add(payment);
    }

    public String getPayments() {
        return payments.stream()
                .map(Payment::toString)
                .collect(Collectors.joining());
    }

    public String getByStatusToString(Status status) {
        return payments.stream()
                .filter(p -> p.getStatus().equals(status))
                .map(Payment::toString)
                .collect(Collectors.joining());
    }

    public List<Payment> getByStatus(Status status) {
        return payments.stream()
                .filter(p -> p.getStatus().equals(status))
                .toList();
    }

    public int getTotalNumberOfPayments() {
        return payments.size();
    }

    public List<Payment> getSuccessfulStatus() {
        return getByStatus(Status.SUCCESS);
    }

    public BigDecimal getTotalAmountSuccessfulPayments() {
        BigDecimal totalPaymentAmount = new BigDecimal(0);
        return getByStatus(Status.SUCCESS).stream()
                .map(Payment::getAmount)
                .reduce(totalPaymentAmount, BigDecimal::add);
    }

    public BigDecimal getAverageSuccessfulPaymentsAmount() {
        List<Payment> payments = getByStatus(Status.SUCCESS);
        BigDecimal totalPaymentAmount = new BigDecimal(0);
        for (Payment payment : payments) {
            totalPaymentAmount = totalPaymentAmount.add(payment.getAmount());
        }

        return totalPaymentAmount
            .divide(BigDecimal.valueOf(getSuccessfulStatus().size()),
                    2,
                    RoundingMode.HALF_EVEN);
    }
}
