package kz.dauren.computerclub.patterns;

import kz.dauren.computerclub.dto.ComputerRequestDto;
import org.springframework.stereotype.Component;

@Component
public class ComputerFactory {

    public Computer createComputer(ComputerRequestDto request) {

        return switch (request.getType()) {
            case GAMING ->
                    new GamingComputer(null, request.getName());
            case OFFICE ->
                    new OfficeComputer(null, request.getName());
        };
    }
}