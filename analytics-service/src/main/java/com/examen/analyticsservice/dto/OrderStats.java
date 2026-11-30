package com.examen.analyticsservice.dto;

import java.io.Serializable;

public class OrderStats implements Serializable {
    private String windowStart;
    private String windowEnd;
    private long orderCount;
    private double totalAmount;

    public OrderStats() {}

    public OrderStats(String windowStart, String windowEnd, long orderCount, double totalAmount) {
        this.windowStart = windowStart;
        this.windowEnd = windowEnd;
        this.orderCount = orderCount;
        this.totalAmount = totalAmount;
    }

    public String getWindowStart() { return windowStart; }
    public void setWindowStart(String windowStart) { this.windowStart = windowStart; }
    public String getWindowEnd() { return windowEnd; }
    public void setWindowEnd(String windowEnd) { this.windowEnd = windowEnd; }
    public long getOrderCount() { return orderCount; }
    public void setOrderCount(long orderCount) { this.orderCount = orderCount; }
    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String windowStart;
        private String windowEnd;
        private long orderCount;
        private double totalAmount;

        public Builder windowStart(String windowStart) { this.windowStart = windowStart; return this; }
        public Builder windowEnd(String windowEnd) { this.windowEnd = windowEnd; return this; }
        public Builder orderCount(long orderCount) { this.orderCount = orderCount; return this; }
        public Builder totalAmount(double totalAmount) { this.totalAmount = totalAmount; return this; }
        public OrderStats build() { return new OrderStats(windowStart, windowEnd, orderCount, totalAmount); }
    }
}