package com.karthika.treasurehunt.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "doors")
public class Door {

    @Id
    private String doorId;

    private int quizCount;

    private boolean trapDoor;

    private String trapType;

    public Door() {
    }

    public Door(String doorId, int quizCount, boolean trapDoor, String trapType) {
        this.doorId = doorId;
        this.quizCount = quizCount;
        this.trapDoor = trapDoor;
        this.trapType = trapType;
    }

    public String getDoorId() {
        return doorId;
    }

    public void setDoorId(String doorId) {
        this.doorId = doorId;
    }

    public int getQuizCount() {
        return quizCount;
    }

    public void setQuizCount(int quizCount) {
        this.quizCount = quizCount;
    }

    public boolean isTrapDoor() {
        return trapDoor;
    }

    public void setTrapDoor(boolean trapDoor) {
        this.trapDoor = trapDoor;
    }

    public String getTrapType() {
        return trapType;
    }

    public void setTrapType(String trapType) {
        this.trapType = trapType;
    }
}