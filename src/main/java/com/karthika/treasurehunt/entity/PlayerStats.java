package com.karthika.treasurehunt.entity;

import jakarta.persistence.*;

@Entity
public class PlayerStats {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    private int totalGames;

    private int totalDeaths;

    private int totalWins;

    private long bestTimeSeconds;

    public PlayerStats() {
    }

    public PlayerStats(Long userId) {
        this.userId = userId;
        this.totalGames = 0;
        this.totalDeaths = 0;
        this.totalWins = 0;
        this.bestTimeSeconds = 0;
    }

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public int getTotalGames() {
        return totalGames;
    }

    public void setTotalGames(int totalGames) {
        this.totalGames = totalGames;
    }

    public int getTotalDeaths() {
        return totalDeaths;
    }

    public void setTotalDeaths(int totalDeaths) {
        this.totalDeaths = totalDeaths;
    }

    public int getTotalWins() {
        return totalWins;
    }

    public void setTotalWins(int totalWins) {
        this.totalWins = totalWins;
    }

    public long getBestTimeSeconds() {
        return bestTimeSeconds;
    }

    public void setBestTimeSeconds(long bestTimeSeconds) {
        this.bestTimeSeconds = bestTimeSeconds;
    }
}