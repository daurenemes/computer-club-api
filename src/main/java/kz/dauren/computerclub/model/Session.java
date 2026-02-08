package kz.dauren.computerclub.model;

import java.time.LocalDateTime;

public class Session {

    private Long id;
    private Long accountId;
    private Long computerId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private double totalCost;

    private Session(Builder builder) {
        this.id = builder.id;
        this.accountId = builder.accountId;
        this.computerId = builder.computerId;
        this.startTime = builder.startTime;
        this.endTime = builder.endTime;
        this.totalCost = builder.totalCost;
    }

    public Long getId() {
        return id;
    }

    public Long getAccountId() {
        return accountId;
    }

    public Long getComputerId() {
        return computerId;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public static class Builder {
        private Long id;
        private Long accountId;
        private Long computerId;
        private LocalDateTime startTime;
        private LocalDateTime endTime;
        private double totalCost;

        public Builder withId(Long id) {
            this.id = id;
            return this;
        }

        public Builder withAccountId(Long accountId) {
            this.accountId = accountId;
            return this;
        }

        public Builder withComputerId(Long computerId) {
            this.computerId = computerId;
            return this;
        }

        public Builder withStartTime(LocalDateTime startTime) {
            this.startTime = startTime;
            return this;
        }

        public Builder withEndTime(LocalDateTime endTime) {
            this.endTime = endTime;
            return this;
        }

        public Builder withTotalCost(double totalCost) {
            this.totalCost = totalCost;
            return this;
        }

        public Session build() {
            return new Session(this);
        }
    }
}