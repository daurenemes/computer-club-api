package kz.dauren.computerclub.dto;

import kz.dauren.computerclub.model.Session;

import java.time.LocalDateTime;

public class SessionResponseDto {

    private Long id;
    private Long accountId;
    private Long computerId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private double totalCost;

    public static SessionResponseDto from(Session session) {
        SessionResponseDto dto = new SessionResponseDto();
        dto.id = session.getId();
        dto.accountId = session.getAccountId();
        dto.computerId = session.getComputerId();
        dto.startTime = session.getStartTime();
        dto.endTime = session.getEndTime();
        dto.totalCost = session.getTotalCost();
        return dto;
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
}