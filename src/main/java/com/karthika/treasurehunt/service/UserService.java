package com.karthika.treasurehunt.service;

import com.karthika.treasurehunt.dto.RegisterRequest;
import com.karthika.treasurehunt.entity.PlayerStats;
import com.karthika.treasurehunt.entity.User;
import com.karthika.treasurehunt.repository.PlayerStatsRepository;
import com.karthika.treasurehunt.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PlayerStatsRepository playerStatsRepository;

    public UserService(
            UserRepository userRepository,
            PlayerStatsRepository playerStatsRepository) {

        this.userRepository = userRepository;
        this.playerStatsRepository = playerStatsRepository;
    }

    public String register(RegisterRequest request) {

        User existing =
                userRepository.findByUsername(
                        request.getUsername()
                );

        if (existing != null) {
            return "Username already exists";
        }

        User user = new User();

        user.setUsername(
                request.getUsername());

        user.setEmail(
                request.getEmail());

        user.setPassword(
                request.getPassword());

        user = userRepository.save(user);

        PlayerStats stats =
                new PlayerStats(user.getId());

        playerStatsRepository.save(stats);

        return "User Registered Successfully";
    }
    public User login(String username,
                      String password) {

        User user =
                userRepository.findByUsername(username);

        System.out.println("LOGIN USER = "
                + user.getId() + " "
                + user.getUsername());

        if (!user.getPassword().equals(password)) {
            throw new RuntimeException("Invalid Password");
        }

        return user;
    }
}