package kz.dauren.computerclub.service;

import kz.dauren.computerclub.dto.SessionResponseDto;
import kz.dauren.computerclub.model.Computer;
import kz.dauren.computerclub.model.Session;
import kz.dauren.computerclub.repository.AccountRepository;
import kz.dauren.computerclub.repository.ComputerRepository;
import kz.dauren.computerclub.repository.SessionRepository;
import kz.dauren.computerclub.utils.TimeCalculator;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SessionService {

    private final SessionRepository sessionRepository;
    private final AccountRepository accountRepository;
    private final ComputerRepository computerRepository;

    public SessionService(SessionRepository sessionRepository,
                          AccountRepository accountRepository,
                          ComputerRepository computerRepository) {
        this.sessionRepository = sessionRepository;
        this.accountRepository = accountRepository;
        this.computerRepository = computerRepository;
    }

    public List<SessionResponseDto> getAllSessions() {
        return sessionRepository.findAll()
                .stream()
                .map(SessionResponseDto::from)
                .toList();
    }

    public SessionResponseDto getSessionById(Long id) {
        return SessionResponseDto.from(sessionRepository.findById(id));
    }

    public SessionResponseDto startSession(Long accountId, Long computerId) {

        Computer computer = computerRepository.findById(computerId);

        if (!computer.isAvailable()) {
            throw new IllegalStateException("Computer is not available");
        }

        computer.setAvailable(false);
        computerRepository.update(computer);

        Session session = new Session.Builder()
                .withAccountId(accountId)
                .withComputerId(computerId)
                .withStartTime(LocalDateTime.now())
                .build();

        sessionRepository.save(session);
        return SessionResponseDto.from(session);
    }

    public SessionResponseDto endSession(Long sessionId) {

        Session session = sessionRepository.findById(sessionId);

        session = new Session.Builder()
                .withId(session.getId())
                .withAccountId(session.getAccountId())
                .withComputerId(session.getComputerId())
                .withStartTime(session.getStartTime())
                .withEndTime(LocalDateTime.now())
                .withTotalCost(
                        TimeCalculator.calculateCost(
                                session.getStartTime(),
                                LocalDateTime.now()
                        )
                )
                .build();

        sessionRepository.update(session);

        Computer computer = computerRepository.findById(session.getComputerId());
        computer.setAvailable(true);
        computerRepository.update(computer);

        return SessionResponseDto.from(session);
    }
}