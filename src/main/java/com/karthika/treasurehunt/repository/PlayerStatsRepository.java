package com.karthika.treasurehunt.repository;

import com.karthika.treasurehunt.entity.PlayerStats;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlayerStatsRepository
        extends JpaRepository<PlayerStats, Long> {

    PlayerStats findByUserId(Long userId);

}