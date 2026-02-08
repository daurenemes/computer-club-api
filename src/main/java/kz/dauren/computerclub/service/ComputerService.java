package kz.dauren.computerclub.service;

import kz.dauren.computerclub.dto.ComputerRequestDto;
import kz.dauren.computerclub.dto.ComputerResponseDto;
import kz.dauren.computerclub.model.Computer;
import kz.dauren.computerclub.patterns.ComputerFactory;
import kz.dauren.computerclub.repository.ComputerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComputerService {

    private final ComputerRepository computerRepository;
    private final ComputerFactory computerFactory;

    public ComputerService(ComputerRepository computerRepository,
                           ComputerFactory computerFactory) {
        this.computerRepository = computerRepository;
        this.computerFactory = computerFactory;
    }

    public List<ComputerResponseDto> getAllComputers() {
        return computerRepository.findAll()
                .stream()
                .map(ComputerResponseDto::from)
                .toList();
    }

    public ComputerResponseDto getComputerById(Long id) {
        Computer computer = computerRepository.findById(id);
        return ComputerResponseDto.from(computer);
    }

    public ComputerResponseDto createComputer(ComputerRequestDto request) {
        Computer computer = computerFactory.createComputer(request);
        computerRepository.save(computer);
        return ComputerResponseDto.from(computer);
    }

    public void updateAvailability(Long id, boolean available) {
        Computer computer = computerRepository.findById(id);
        computer.setAvailable(available);
        computerRepository.update(computer);
    }

    public void deleteComputer(Long id) {
        computerRepository.deleteById(id);
    }
}