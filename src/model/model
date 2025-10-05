package model;

public class HoaDonItem {
    private String invoiceCode;
    private String productCode;
    private int qty;
    private double price;

    public HoaDonItem(String invoiceCode, String productCode, int qty, double price) {
        this.invoiceCode = invoiceCode; this.productCode = productCode; this.qty = qty; this.price = price;
    }
    public String getInvoiceCode() { return invoiceCode; }
    public String getProductCode() { return productCode; }
    public int getQty() { return qty; }
    public double getPrice() { return price; }
    public double getLineTotal(){ return price * qty; }
}
