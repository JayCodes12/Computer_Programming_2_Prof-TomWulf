import java.util.ArrayList;

public class Invoice {
    private String title;
    private Customer customer;
    private ArrayList<LineItem> lineItems;

    public Invoice(String title, Customer customer) {
        this.title = title;
        this.customer = customer;
        lineItems = new ArrayList<>();
    }

    public void addLineItem(LineItem item) {
        lineItems.add(item);
    }

    public double calculateTotal() {
        double total = 0;

        for (LineItem item : lineItems) {
            total += item.getLineTotal();
        }

        return total;
    }

    public String getInvoiceText() {
        StringBuilder sb = new StringBuilder();

        sb.append(title).append("\n\n");
        sb.append("Customer:\n");
        sb.append(customer.getName()).append("\n");
        sb.append(customer.getAddress()).append("\n\n");

        sb.append("Items:\n");

        for (LineItem item : lineItems) {
            sb.append(item.getProduct().getName())
                    .append(" | Qty: ")
                    .append(item.getQuantity())
                    .append(" | Total: $")
                    .append(String.format("%.2f", item.getLineTotal()))
                    .append("\n");
        }

        sb.append("\nAmount Due: $")
                .append(String.format("%.2f", calculateTotal()));

        return sb.toString();
    }
}