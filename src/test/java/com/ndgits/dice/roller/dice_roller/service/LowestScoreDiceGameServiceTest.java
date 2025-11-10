package com.ndgits.dice.roller.dice_roller.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.mockito.Spy;
import org.springframework.boot.test.context.SpringBootTest;

import com.ndgits.dice.roller.dice_roller.DiceRollerApplicationTestConfig;

@SpringBootTest(classes = {DiceRollerApplicationTestConfig.class})
class LowestScoreDiceGameServiceTest {
	@Spy
	LowestScoreDiceGameService lowestScoreDiceGame;
	
	@ParameterizedTest
	@ArgumentsSource(DiceInputArgumentProvider.class)
	void testLowestScoreDiceGame(List<Integer> diceInput, int expectedTotal) {
		List<Integer> dice = new ArrayList<>();
		dice.addAll(diceInput);
		int total = lowestScoreDiceGame.applyRules(dice);
		assertThat(total).isEqualTo(expectedTotal);
	}
	
	@Test 
	void testTotal() {
		List<List<Integer>> simulatedScoreInput = List.of(
				List.of(3,1,3,6,6)
				, List.of(2, 5, 5)
				, List.of(6,6)
				, List.of(3)
		);
		int totalScore = lowestScoreDiceGame.playGame(simulatedScoreInput);
		assertThat(totalScore).isEqualTo(8);
	}
}
class DiceInputArgumentProvider implements ArgumentsProvider {
	@Override
	public Stream<? extends Arguments> provideArguments(ExtensionContext context) throws Exception {
		List<Arguments> arguments = new ArrayList<>();
		
		arguments.add(Arguments.of(List.of(3,1,3,6,6), 0)); 
		arguments.add(Arguments.of(List.of(2, 5, 5), 2)); 
		arguments.add(Arguments.of(List.of(6, 6), 6)); 
		arguments.add(Arguments.of(List.of(3), 0)); 

		return arguments.stream();
	}
}
