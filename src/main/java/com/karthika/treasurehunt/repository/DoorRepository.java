package com.karthika.treasurehunt.repository;

import com.karthika.treasurehunt.entity.Door;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DoorRepository extends JpaRepository<Door, String> {
}