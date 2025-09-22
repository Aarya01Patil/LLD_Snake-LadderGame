package snl.cli;

import snl.board.Board;
import snl.game.GameRules;
import snl.player.Player;
import snl.dice.Dice;

import java.util.*;

public class ConsoleRunner {
	private final Board board;
	private final List<Player> players;
	private final GameRules rules;
	private final Dice dice;
	private final Map<Player, Integer> positions;
	private final Map<Player, Boolean> started;
	private final Map<Player, Integer> consecutiveSixCount;
	private final Set<Player> skipNextTurn;

	public ConsoleRunner(Board board, List<Player> players, GameRules rules) {
		this.board = board;
		this.players = new ArrayList<>(players);
		this.rules = rules;
		this.dice = Dice.getInstance();
		this.positions = new HashMap<>();
		this.started = new HashMap<>();
		this.consecutiveSixCount = new HashMap<>();
		this.skipNextTurn = new HashSet<>();
		for (Player p : players) {
			positions.put(p, 0);
			started.put(p, false);
			consecutiveSixCount.put(p, 0);
		}
	}

	public Optional<Player> playInteractive(Scanner scanner) {
		int currentIdx = 0;
		while (true) {
			Player current = players.get(currentIdx);
			printBoardState();
			System.out.println();
			System.out.println("Turn: " + current.getName() + (current.isBot() ? " [BOT]" : " [HUMAN]"));
			if (skipNextTurn.remove(current)) {
				System.out.println("Skipped due to third 6 rule.");
				currentIdx = (currentIdx + 1) % players.size();
				continue;
			}
			if (!current.isBot()) {
				System.out.print("Press Enter to roll, or 'q' then Enter to quit: ");
				String line = scanner.nextLine();
				if (line != null && line.trim().equalsIgnoreCase("q")) {
					System.out.println("Quitting game.");
					return Optional.empty();
				}
			} else {
				try { Thread.sleep(350); } catch (InterruptedException ignored) {}
			}

			int roll = dice.roll();
			boolean isSix = roll == 6;
			System.out.println(current.getName() + " rolled: " + roll);

			if (!started.get(current)) {
				if (rules.startStrategy.canStart(roll)) {
					started.put(current, true);
					System.out.println(current.getName() + " started!");
				} else {
					System.out.println(current.getName() + " cannot start yet (needs start rule).");
					resetSix(current, isSix);
					currentIdx = (currentIdx + 1) % players.size();
					continue;
				}
			}

			int oldPos = positions.get(current);
			int tentative = oldPos + roll;
			int newPos = tentative;
			if (tentative <= board.getLastCell()) {
				int after = resolveEntities(tentative);
				newPos = after;
				if (tentative != after) {
					System.out.println("Entity at " + tentative + " -> " + after);
				}
			}

			if (rules.killRuleStrategy.isKillAllowed()) {
				for (Player p : players) {
					if (p != current && positions.get(p) == newPos && newPos != 0) {
						System.out.println(current.getName() + " landed on " + p.getName() + ", sending them to start!");
						positions.put(p, 0);
						started.put(p, false);
					}
				}
			}

			positions.put(current, newPos);
			System.out.println(current.getName() + ": " + oldPos + " -> " + newPos);

			if (rules.winStrategy.hasWon(newPos, board.getLastCell())) {
				System.out.println("Winner: " + current.getName());
				return Optional.of(current);
			}

			if (isSix) {
				int count = consecutiveSixCount.get(current) + 1;
				consecutiveSixCount.put(current, count);
				if (count == 3) {
					int action = rules.consecutiveSixStrategy.onThirdSix();
					System.out.println("Third consecutive 6! Action code: " + action);
					if (action == 1) {
						positions.put(current, 0);
						started.put(current, false);
					}
					if (action == 2) {
						skipNextTurn.add(current);
					}
					consecutiveSixCount.put(current, 0);
				} else {
					System.out.println("Six gives an extra turn.");
					continue;
				}
			} else {
				consecutiveSixCount.put(current, 0);
			}

			currentIdx = (currentIdx + 1) % players.size();
		}
	}

	private int resolveEntities(int cell) {
		int current = cell;
		Set<Integer> seen = new HashSet<>();
		while (true) {
			if (!seen.add(current)) break;
			int dest = board.resolveEntityEffect(current);
			if (dest == current) break;
			current = dest;
		}
		return current;
	}

	private void resetSix(Player p, boolean isSix) {
		if (isSix) {
			consecutiveSixCount.put(p, 0);
		}
	}

	private void printBoardState() {
		System.out.print("Positions: ");
		for (Player p : players) {
			System.out.print(p.getName() + "=" + positions.get(p) + "  ");
		}
		System.out.println("| LastCell=" + board.getLastCell());
	}
}


