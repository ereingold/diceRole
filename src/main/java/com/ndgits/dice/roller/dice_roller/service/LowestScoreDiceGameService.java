package com.ndgits.dice.roller.dice_roller.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class LowestScoreDiceGameService {
	public int playGame(List<List<Integer>> simulatedScoreInput) {


		//convert to array lists
		List<List<Integer>> simulatedScore = simulatedScoreInput.stream().map(this::initSimulatedScore).toList();
		int totalScore = simulatedScore.stream().map(this::applyRules).mapToInt(Integer::intValue).sum();

		System.out.println("Total Score: " + totalScore);
		
		return totalScore;
	}

	protected List<Integer> initSimulatedScore(List<Integer> diceInput){
		List<Integer> dice = new ArrayList<>();
		dice.addAll(diceInput);
		return dice;
	}

	protected Integer applyRules(List<Integer> dice){
		int roleScore = 0;
		System.out.println("Rolled dice: " + dice);
		if (dice.contains(3)) {
			dice.removeIf(die -> die == 3);
			System.out.println("Removed all 3s. Score for this roll: 0");
		} else {
			int min = Collections.min(dice);
			dice.remove(Integer.valueOf(min));
			roleScore += min;

			System.out.println("Removed lowest die (" + min + "). Score for this roll: " + min);
		}
		return roleScore;
	}
}
