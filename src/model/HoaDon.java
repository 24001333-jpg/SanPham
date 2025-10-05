package model;

import java.time.LocalDateTime;

public class HoaDon {
    private String code;
    private String customerCode;
    private LocalDateTime createdAt;
    private double total;

    public HoaDon(String code, String customerCode, LocalDateTime createdAt, double total) {
        this.code = code; this.customerCode = customerCode; this.createdAt = createdAt; this.total = total;
    }
    public String getCode() { return code; }
    public String getCustomerCode() { return customerCode; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public double getTotal() { return total; }
}
