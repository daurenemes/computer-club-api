package kz.dauren.computerclub.dto;

import kz.dauren.computerclub.patterns.ComputerType;

public class ComputerRequestDto {

    private String name;
    private ComputerType type;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ComputerType getType() {
        return type;
    }

    public void setType(ComputerType type) {
        this.type = type;
    }
}