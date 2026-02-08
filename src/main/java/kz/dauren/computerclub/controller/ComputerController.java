package kz.dauren.computerclub.controller;

import kz.dauren.computerclub.dto.ComputerRequestDto;
import kz.dauren.computerclub.dto.ComputerResponseDto;
import kz.dauren.computerclub.service.ComputerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/computers")
public class ComputerController {

    private final ComputerService computerService;

    public ComputerController(ComputerService computerService) {
        this.computerService = computerService;
    }

    @GetMapping
    public ResponseEntity<List<ComputerResponseDto>> getAllComputers() {
        return ResponseEntity.ok(computerService.getAllComputers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ComputerResponseDto> getComputerById(@PathVariable Long id) {
        return ResponseEntity.ok(computerService.getComputerById(id));
    }

    @PostMapping
    public ResponseEntity<ComputerResponseDto> createComputer(
            @RequestBody ComputerRequestDto request) {

        ComputerResponseDto created =
                computerService.createComputer(request);

        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}/availability")
    public ResponseEntity<Void> updateAvailability(
            @PathVariable Long id,
            @RequestParam boolean available) {

        computerService.updateAvailability(id, available);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteComputer(@PathVariable Long id) {
        computerService.deleteComputer(id);
        return ResponseEntity.noContent().build();
    }
}