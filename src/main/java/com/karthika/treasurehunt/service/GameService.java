package com.karthika.treasurehunt.service;

import com.karthika.treasurehunt.entity.Door;
import com.karthika.treasurehunt.entity.DoorConnection;
import com.karthika.treasurehunt.entity.PlayerStats;
import com.karthika.treasurehunt.repository.DoorConnectionRepository;
import com.karthika.treasurehunt.repository.DoorRepository;
import com.karthika.treasurehunt.repository.PlayerStatsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.karthika.treasurehunt.entity.GameHistory;
import com.karthika.treasurehunt.repository.GameHistoryRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.time.LocalDateTime;


import java.util.List;

@Service
public class GameService {
    @Autowired
    private GameHistoryRepository gameHistoryRepository;
    @Autowired
    private PlayerStatsRepository playerStatsRepository;
    private final DoorRepository doorRepository;
    private final DoorConnectionRepository connectionRepository;


    public GameService(DoorRepository doorRepository,
                       DoorConnectionRepository connectionRepository) {

        this.doorRepository = doorRepository;
        this.connectionRepository = connectionRepository;
    }

    public List<Door> getAllDoors() {
        return doorRepository.findAll();
    }

    public Door getDoor(String doorId) {
        return doorRepository.findById(doorId).orElse(null);
    }

    public String getDoorEffect(String doorId) {

        Door door =
                doorRepository.findById(doorId)
                        .orElse(null);

        if (door == null) {
            return "NONE";
        }

        return door.getTrapType();
    }

    public List<DoorConnection> getNextDoors(String doorId) {
        return connectionRepository.findByFromDoor(doorId);
    }


    public List<String> getNextDoorNames(String doorId) {

        return connectionRepository
                .findByFromDoor(doorId)
                .stream()
                .map(DoorConnection::getToDoor)
                .toList();
    }

    public void recordDeath(
            PlayerStats stats,
            long timeTaken
    ) {

        stats.setTotalGames(
                stats.getTotalGames() + 1
        );

        stats.setTotalDeaths(
                stats.getTotalDeaths() + 1
        );

        playerStatsRepository.save(stats);

        GameHistory history =
                new GameHistory();

        history.setUserId(
                stats.getUserId()
        );

        history.setResult("DEATH");

        history.setTimeTaken(timeTaken);

        history.setPlayedAt(
                LocalDateTime.now()
        );

        gameHistoryRepository.save(history);
    }
    public void recordWin(
            PlayerStats stats,
            long timeTaken
    ) {

        stats.setTotalGames(
                stats.getTotalGames() + 1
        );

        stats.setTotalWins(
                stats.getTotalWins() + 1
        );

        if (stats.getBestTimeSeconds() == 0
                || timeTaken < stats.getBestTimeSeconds()) {

            stats.setBestTimeSeconds(timeTaken);
        }

        playerStatsRepository.save(stats);

        GameHistory history =
                new GameHistory();

        history.setUserId(
                stats.getUserId()
        );

        history.setResult("WIN");

        history.setTimeTaken(timeTaken);

        history.setPlayedAt(
                LocalDateTime.now()
        );

        gameHistoryRepository.save(history);
    }
    public PlayerStats getPlayerStats(Long userId) {
        return playerStatsRepository.findByUserId(userId);
    }
    @GetMapping("/history/{userId}")
    public List<GameHistory> getHistory(
            @PathVariable Long userId) {

        return gameHistoryRepository.findByUserId(userId);
    }

}
