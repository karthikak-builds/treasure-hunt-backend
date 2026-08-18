package com.karthika.treasurehunt.controller;

import com.karthika.treasurehunt.dto.LoginRequest;
import com.karthika.treasurehunt.dto.RegisterRequest;
import com.karthika.treasurehunt.entity.PlayerStats;
import com.karthika.treasurehunt.entity.User;
import com.karthika.treasurehunt.repository.PlayerStatsRepository;
import com.karthika.treasurehunt.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.karthika.treasurehunt.service.UserService;

@RestController
@RequestMapping("/api/users")
@CrossOrigin("*")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PlayerStatsRepository playerStatsRepository;

    @PostMapping("/register")
    public String register(
            @RequestBody RegisterRequest request
    ) {
        System.out.println("Username = " + request.getUsername());
        System.out.println("Email = " + request.getEmail());
        System.out.println("Password = " + request.getPassword());
        System.out.println("REGISTER CALLED");


        User existingUser =
                userRepository.findByUsername(request.getUsername());

        System.out.println("Existing User = " + existingUser);


        if(existingUser != null){
            return "Username already exists";
        }

        User existingEmail =
                userRepository.findByEmail(
                        request.getEmail()
                );

        if(existingEmail != null){
            return "Email already exists";
        }

        User user = new User();

        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        User savedUser =
                userRepository.save(user);

        PlayerStats stats =
                new PlayerStats();

        stats.setUserId(savedUser.getId());
        stats.setTotalGames(0);
        stats.setTotalDeaths(0);
        stats.setTotalWins(0);
        stats.setBestTimeSeconds(0);

        playerStatsRepository.save(stats);

        return "Registration Successful";
    }
    @Autowired
    private UserService userService;
    @PostMapping("/login")
    public User login(
            @RequestBody LoginRequest request
    ) {

        System.out.println("LOGIN CALLED");
        System.out.println("INPUT = " + request.getUsername());

        User user =
                userRepository.findByUsernameOrEmail(
                        request.getUsername(),
                        request.getUsername()
                );

        System.out.println("FOUND USER = " + user);

        if(user == null){
            throw new RuntimeException("User not found");
        }

        if(!user.getPassword().equals(request.getPassword())){
            throw new RuntimeException("Invalid password");
        }

        return user;
    }
}