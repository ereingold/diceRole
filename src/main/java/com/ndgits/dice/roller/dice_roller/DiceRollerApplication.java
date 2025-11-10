package com.ndgits.dice.roller.dice_roller;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

import com.ndgits.dice.roller.dice_roller.service.LowestScoreDiceGameService;

@SpringBootApplication
public class DiceRollerApplication {
	@Autowired
	LowestScoreDiceGameService lowestScoreDiceGame;
    private static final int NUM_DICE = 5;
    private static final int DIE_SIDES = 6;
    private static final Random random = new Random();


    private static int rollDie() {
        return random.nextInt(DIE_SIDES) + 1;
    }

    
	public static void main(String[] args) {
		SpringApplication.run(DiceRollerApplication.class, args);
	}
	
	@EventListener(ApplicationReadyEvent.class)
	public void runLowestScroreDiceGameSimulation() {
		List<List<Integer>> simulatedScoreInput = new ArrayList<>();
		
		for(int i = 0; i < 1000; i++) {
	        List<Integer> dice = new ArrayList<>();
	        for (int y = 0; y < NUM_DICE; y++) {
	            dice.add(rollDie());
	        }
	        
	        simulatedScoreInput.add(dice);

		}

		lowestScoreDiceGame.playGame(simulatedScoreInput);
		System.exit(0);
	}

}
