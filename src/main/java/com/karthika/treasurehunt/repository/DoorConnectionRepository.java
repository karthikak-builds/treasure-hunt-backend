package com.karthika.treasurehunt.repository;

import com.karthika.treasurehunt.entity.DoorConnection;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DoorConnectionRepository
        extends JpaRepository<DoorConnection, Long> {

    List<DoorConnection> findByFromDoor(String fromDoor);
}