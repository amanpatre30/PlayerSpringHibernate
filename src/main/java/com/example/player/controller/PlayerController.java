package com.example.player.controller;

import com.example.player.model.Player;
import org.springframework.web.bind.annotation.*;
import com.example.player.service.PlayerJpaService;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
 
// Write your code here
@RestController
public class PlayerController{

    @Autowired
    private PlayerJpaService playerJpaService;

    @GetMapping("/players")
    public List<Player> getPlayer(){
        return playerJpaService.getPlayer();
    }

    @PostMapping("/players")
    public Player addPlayer(@RequestBody Player player){
        return playerJpaService.addPlayer(player);
    }

    @GetMapping("/players/{playerId}")
    public Player getPlayerById(@PathVariable("playerId") int playerId){
        return playerJpaService.getPlayerById(playerId);
    }

    @PutMapping("/players/{playerId}")
    public Player updatePlayer(@PathVariable("playerId") int playerId, @RequestBody Player player){
        return playerJpaService.updatePlayer(playerId , player);
    }

    @DeleteMapping("/players/{playerId}")
    public void deletePlayer(@PathVariable("playerId") int playerId){
        playerJpaService.deletePlayer(playerId);
    }
}