package kz.dauren.computerclub.controller;

import kz.dauren.computerclub.dto.SessionResponseDto;
import kz.dauren.computerclub.service.SessionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sessions")
public class SessionController {

    private final SessionService sessionService;

    public SessionController(SessionService sessionService) {
        this.sessionService = sessionService;
    }

    @GetMapping
    public ResponseEntity<List<SessionResponseDto>> getAllSessions() {
        return ResponseEntity.ok(sessionService.getAllSessions());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SessionResponseDto> getSessionById(@PathVariable Long id) {
        return ResponseEntity.ok(sessionService.getSessionById(id));
    }

    @PostMapping("/start")
    public ResponseEntity<SessionResponseDto> startSession(
            @RequestParam Long accountId,
            @RequestParam Long computerId) {

        SessionResponseDto session =
                sessionService.startSession(accountId, computerId);

        return new ResponseEntity<>(session, HttpStatus.CREATED);
    }

    @PostMapping("/{id}/end")
    public ResponseEntity<SessionResponseDto> endSession(@PathVariable Long id) {
        return ResponseEntity.ok(sessionService.endSession(id));
    }
}