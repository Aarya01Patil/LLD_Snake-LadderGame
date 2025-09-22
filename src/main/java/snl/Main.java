package snl;

import snl.board.*;
import snl.game.*;
import snl.player.*;
import snl.strategy.impl.*;
import snl.cli.ConsoleRunner;

import java.util.*;

public class Main {
	public static void main(String[] args) {
		int n = 10;
		Board board = BoardFactory.randomBoard(n, 6, 6, 42L);
		List<Player> players = Arrays.asList(new HumanPlayer("Alice"), new BotPlayer("Bot-1"));
		GameRules rules = new GameRules(
			new StartOnSix(),
			new WinReachOrCross(),
			new KillAllowed(),
			new ThirdSixSkipNext()
		);
		ConsoleRunner runner = new ConsoleRunner(board, players, rules);
		try (Scanner scanner = new Scanner(System.in)) {
			runner.playInteractive(scanner);
		}
	}
}


