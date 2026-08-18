package com.karthika.treasurehunt.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "door_connections")
public class DoorConnection {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fromDoor;

    private String toDoor;

    public DoorConnection() {
    }

    public DoorConnection(String fromDoor, String toDoor) {
        this.fromDoor = fromDoor;
        this.toDoor = toDoor;
    }

    public Long getId() {
        return id;
    }

    public String getFromDoor() {
        return fromDoor;
    }

    public void setFromDoor(String fromDoor) {
        this.fromDoor = fromDoor;
    }

    public String getToDoor() {
        return toDoor;
    }

    public void setToDoor(String toDoor) {
        this.toDoor = toDoor;
    }
}