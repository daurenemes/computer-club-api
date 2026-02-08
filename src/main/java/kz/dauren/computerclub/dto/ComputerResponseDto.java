package kz.dauren.computerclub.dto;

import kz.dauren.computerclub.model.Computer;

public class ComputerResponseDto {

    private Long id;
    private String name;
    private boolean available;
    private double pricePerHour;

    public static ComputerResponseDto from(Computer computer) {
        ComputerResponseDto dto = new ComputerResponseDto();
        dto.id = computer.getId();
        dto.name = computer.getName();
        dto.available = computer.isAvailable();
        dto.pricePerHour = computer.getPricePerHour();
        return dto;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public boolean isAvailable() {
        return available;
    }

    public double getPricePerHour() {
        return pricePerHour;
    }
}