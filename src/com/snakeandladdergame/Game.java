package com.snakeandladdergame;

import java.util.Scanner;

public class Game {

	public static boolean continueGame(Scanner sc) {

		while (true) {

			System.out.println(Colors.CYAN + "\n=========================================" + "\n1. Continue Game"
					+ "\n2. Quit Game" + "\n=========================================" + Colors.RESET);

			System.out.print("Enter Choice : ");

			int choice = sc.nextInt();
			sc.nextLine();

			if (choice == 1)
				return true;

			if (choice == 2)
				return false;

			System.out.println(Colors.RED + "Invalid Choice! Please enter 1 or 2." + Colors.RESET);
		}
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		String[] playerColors = { Colors.RED, Colors.GREEN, Colors.YELLOW, Colors.BLUE, Colors.PURPLE, Colors.CYAN };

		System.out.println(Colors.CYAN + "=========================================\n"
				+ "      SNAKE AND LADDER GAME 🎲\n" + "=========================================" + Colors.RESET);

		int count;

		while (true) {

			System.out.print("Enter Number of Players (2-6): ");
			count = sc.nextInt();
			sc.nextLine();

			if (count >= 2 && count <= 6)
				break;

			System.out.println(Colors.RED + "❌ Invalid Input! Please enter between 2 and 6." + Colors.RESET);
		}

		Player[] players = new Player[count];

		for (int i = 0; i < count; i++) {

			System.out.print(playerColors[i] + "Enter Player " + (i + 1) + " Name: " + Colors.RESET);

			String name = sc.nextLine();

			players[i] = new Player(name);
		}

		Dice dice = new Dice();
		SnakeAndLadder board = new SnakeAndLadder();

		int currentPlayerIndex = 0;

		boolean[] finished = new boolean[count];
		String[] rankings = new String[count];

		int finishedPlayers = 0;
		int rank = 1;

		boolean firstWinnerDeclared = false;

		while (true) {

			Player currentPlayer = players[currentPlayerIndex];

			if (finished[currentPlayerIndex]) {

				currentPlayerIndex = (currentPlayerIndex + 1) % count;

				continue;
			}

			String currentColor = playerColors[currentPlayerIndex];

			System.out.println(currentColor + "\n=========================================" + "\n🎯 "
					+ currentPlayer.getName().toUpperCase() + "'s TURN" + "\n========================================="
					+ Colors.RESET);

			System.out.println("Press ENTER to Roll Dice...");
			sc.nextLine();

			int diceValue = dice.roll();

			System.out.println(Colors.YELLOW + "🎲 Dice Rolled : " + diceValue + Colors.RESET);

			int newPosition = currentPlayer.getPosition() + diceValue;

			if (newPosition <= 100) {

				newPosition = board.checkPosition(newPosition);

				currentPlayer.setPosition(newPosition);

			} else {

				System.out.println(Colors.RED + "❌ Need exact number to reach 100!" + Colors.RESET);
			}

			System.out.println(currentColor + "📍 Current Position : " + currentPlayer.getPosition() + Colors.RESET);

			// Score Board

			System.out.println(Colors.CYAN + "\n📊 SCORE BOARD" + Colors.RESET);

			System.out.println("--------------------------------");

			for (int i = 0; i < players.length; i++) {

				System.out.println(playerColors[i]
						+ String.format("%-15s : %d", players[i].getName(), players[i].getPosition()) + Colors.RESET);
			}

			System.out.println("--------------------------------");

			// Winner Logic

			if (currentPlayer.getPosition() == 100 && !finished[currentPlayerIndex]) {

				finished[currentPlayerIndex] = true;

				rankings[rank - 1] = currentPlayer.getName();

				System.out.println(
						Colors.GREEN + "\n🏆 " + currentPlayer.getName() + " secured Rank #" + rank + Colors.RESET);

				rank++;
				finishedPlayers++;

				// Ask only after first winner

				if (!firstWinnerDeclared) {

					firstWinnerDeclared = true;

					System.out.println(Colors.GREEN + "\n🎉 FIRST WINNER : " + currentPlayer.getName() + Colors.RESET);

					boolean continueGame = continueGame(sc);

					if (!continueGame) {

						System.out.println(Colors.RED + "\nGame Ended By User!" + Colors.RESET);

						break;
					}
				}

				// Only one player left

				if (finishedPlayers == count - 1) {

					for (int i = 0; i < count; i++) {

						if (!finished[i]) {

							rankings[rank - 1] = players[i].getName();

							System.out.println(Colors.RED + "\n😢 " + players[i].getName() + " secured Last Rank #"
									+ rank + Colors.RESET);
						}
					}

					break;
				}
			}

			do {

				currentPlayerIndex = (currentPlayerIndex + 1) % count;

			} while (finished[currentPlayerIndex]);
		}

		// Final Rankings

		System.out.println(Colors.CYAN + "\n=========================================" + "\n🏆 FINAL RANKINGS"
				+ "\n=========================================" + Colors.RESET);

		for (int i = 0; i < rankings.length; i++) {

			if (rankings[i] == null)
				continue;

			String medal = "";

			if (i == 0)
				medal = "🥇";
			else if (i == 1)
				medal = "🥈";
			else if (i == 2)
				medal = "🥉";
			else
				medal = "🏅";

			System.out.println(medal + " Rank " + (i + 1) + " : " + rankings[i]);
		}

		sc.close();
	}
}