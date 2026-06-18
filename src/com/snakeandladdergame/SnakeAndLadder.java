package com.snakeandladdergame;

import java.util.HashMap;
import java.util.Map;

public class SnakeAndLadder {

	private Map<Integer, Integer> snakes = new HashMap<>();
	private Map<Integer, Integer> ladders = new HashMap<>();

	public SnakeAndLadder() {

		// Snakes
		snakes.put(99, 54);
		snakes.put(70, 55);
		snakes.put(52, 42);
		snakes.put(25, 2);

		// Ladders
		ladders.put(6, 25);
		ladders.put(11, 40);
		ladders.put(46, 90);
		ladders.put(60, 85);
	}

	public int checkPosition(int position) {

		if (snakes.containsKey(position)) {

			System.out.println(Colors.RED + "🐍 Oops! Snake Bite! Moving Down..." + Colors.RESET);

			return snakes.get(position);
		}

		if (ladders.containsKey(position)) {

			System.out.println(Colors.GREEN + "🪜 Great! You Climbed a Ladder!" + Colors.RESET);

			return ladders.get(position);
		}

		return position;
	}
}