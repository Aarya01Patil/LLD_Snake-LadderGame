package snl.game;

import snl.board.Board;
import snl.board.BoardEntity;
import snl.dice.Dice;
import snl.player.Player;

import java.util.*;

public class Game {
	private final Board board;
	private final List<Player> players;
	private final GameRules rules;
	private final Dice dice;
	private final Map<Player, Integer> positions;
	private final Map<Player, Boolean> started;
	private final Map<Player, Integer> consecutiveSixCount;
	private final Set<Player> skipNextTurn;

	public Game(Board board, List<Player> players, GameRules rules) {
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

	public Optional<Player> playUntilWin() {
		int currentIdx = 0;
		while (true) {
			Player current = players.get(currentIdx);
			if (skipNextTurn.remove(current)) {
				currentIdx = (currentIdx + 1) % players.size();
				continue;
			}
			int roll = dice.roll();
			boolean isSix = roll == 6;
			if (!started.get(current)) {
				if (rules.startStrategy.canStart(roll)) {
					started.put(current, true);
				} else {
					currentIdx = (currentIdx + 1) % players.size();
					resetSix(current, isSix);
					continue;
				}
			}

			int oldPos = positions.get(current);
			int tentative = oldPos + roll;
			int newPos = tentative;
			if (tentative <= board.getLastCell()) {
				newPos = resolveEntities(tentative);
			}

			if (rules.killRuleStrategy.isKillAllowed()) {
				for (Player p : players) {
					if (p != current && positions.get(p) == newPos && newPos != 0) {
						positions.put(p, 0);
						started.put(p, false);
					}
				}
			}

			positions.put(current, newPos);

			if (rules.winStrategy.hasWon(newPos, board.getLastCell())) {
				return Optional.of(current);
			}

			if (isSix) {
				int count = consecutiveSixCount.get(current) + 1;
				consecutiveSixCount.put(current, count);
				if (count == 3) {
					int action = rules.consecutiveSixStrategy.onThirdSix();
					if (action == 1) {
						positions.put(current, 0);
						started.put(current, false);
					}
					if (action == 2) {
						skipNextTurn.add(current);
					}
					consecutiveSixCount.put(current, 0);
				} else {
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

	public Map<Player, Integer> getPositionsSnapshot() { return new HashMap<>(positions); }
}


