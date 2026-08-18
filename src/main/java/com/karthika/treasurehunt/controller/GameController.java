package com.karthika.treasurehunt.controller;
import com.karthika.treasurehunt.entity.*;
import com.karthika.treasurehunt.dto.GameResponse;
import com.karthika.treasurehunt.dto.QuizAnswerRequest;
import com.karthika.treasurehunt.service.GameService;
import com.karthika.treasurehunt.service.QuizService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Random;

@RestController
@RequestMapping("/api/game")
@CrossOrigin("*")
public class GameController {

    private final GameService gameService;
    private final QuizService quizService;

    public GameController(GameService gameService,
                          QuizService quizService) {

        this.gameService = gameService;
        this.quizService = quizService;
    }
    @PostMapping("/test/win")
    public String testWin() {

        PlayerStats stats =
                gameService.getPlayerStats(1L);

        gameService.recordWin(
                stats,
                25
        );

        return "WIN SAVED";
    }
    @GetMapping("/doors")
    public List<Door> getDoors() {
        return gameService.getAllDoors();
    }

    @GetMapping("/door/{doorId}")
    public Door getDoor(@PathVariable String doorId) {
        return gameService.getDoor(doorId);
    }

    @GetMapping("/next/{doorId}")
    public List<DoorConnection> nextDoors(
            @PathVariable String doorId) {

        return gameService.getNextDoors(doorId);
    }

    @GetMapping("/quiz/{doorId}")
    public List<Quiz> getQuiz(
            @PathVariable String doorId) {

        return quizService.getQuizByDoor(doorId);
    }

    @PostMapping("/quiz/submit")
    public GameResponse submitQuiz(
            @RequestBody QuizAnswerRequest request) {

        boolean correct =
                quizService.checkAnswer(
                        request.getQuizId(),
                        request.getAnswer());

        if (!correct) {

            return new GameResponse(
                    false,
                    "WRONG_ANSWER",
                    null
            );
        }

        String effect =
                gameService.getDoorEffect(
                        request.getDoorId());

        return new GameResponse(
                true,
                effect,
                gameService.getNextDoorNames(
                        request.getDoorId())
        );
    }

    @GetMapping("/history/{userId}")
    public List<GameHistory> getHistory(
            @PathVariable Long userId) {

        return gameService.getHistory(userId);
    }
    @PostMapping("/test/death")
    public String testDeath() {

        PlayerStats stats =
                gameService.getPlayerStats(1L);

        gameService.recordDeath(
                stats,
                40
        );

        return "DEATH SAVED";
    }
    @GetMapping("/stats/{userId}")
    public PlayerStats getStats(
            @PathVariable Long userId) {

        return gameService.getPlayerStats(userId);
    }


    @PostMapping("/rps")
    public Map<String, String> playRPS(
            @RequestBody Map<String, String> request) {

        String player = request.get("playerChoice");

        String[] choices = {
                "ROCK",
                "PAPER",
                "SCISSORS"
        };

        String computer =
                choices[new Random().nextInt(3)];

        String result;

        if (player.equals(computer)) {

            result = "DRAW";

        } else if (
                (player.equals("ROCK") && computer.equals("SCISSORS")) ||
                        (player.equals("PAPER") && computer.equals("ROCK")) ||
                        (player.equals("SCISSORS") && computer.equals("PAPER"))
        ) {

            result = "WIN";

        } else {

            result = "LOSE";
        }

        return Map.of(
                "playerChoice", player,
                "computerChoice", computer,
                "result", result
        );
    }
    @PostMapping("/save-result")
    public void saveResult(
            @RequestBody Map<String, Object> request) {

        System.out.println("SAVE RESULT API CALLED");
        System.out.println(request);

        Long userId =
                Long.valueOf(request.get("userId").toString());

        String result =
                request.get("result").toString();

        int timeTaken =
                Integer.parseInt(request.get("timeTaken").toString());

        PlayerStats stats =
                gameService.getPlayerStats(userId);

        if ("WIN".equals(result)) {

            gameService.recordWin(stats, timeTaken);

        } else {

            gameService.recordDeath(stats, timeTaken);
        }
    }
    } // class ends here


