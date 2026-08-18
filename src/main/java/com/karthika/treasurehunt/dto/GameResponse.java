package com.karthika.treasurehunt.dto;

import java.util.List;

public class GameResponse {

    private boolean correct;
    private String message;
    private List<String> nextDoors;

    public GameResponse() {
    }

    public GameResponse(
            boolean correct,
            String message,
            List<String> nextDoors) {

        this.correct = correct;
        this.message = message;
        this.nextDoors = nextDoors;
    }

    public boolean isCorrect() {
        return correct;
    }

    public void setCorrect(boolean correct) {
        this.correct = correct;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<String> getNextDoors() {
        return nextDoors;
    }

    public void setNextDoors(List<String> nextDoors) {
        this.nextDoors = nextDoors;
    }
}