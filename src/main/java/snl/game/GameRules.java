package snl.game;

import snl.strategy.*;

public class GameRules {
	public final StartStrategy startStrategy;
	public final WinStrategy winStrategy;
	public final KillRuleStrategy killRuleStrategy;
	public final ConsecutiveSixStrategy consecutiveSixStrategy;

	public GameRules(StartStrategy startStrategy, WinStrategy winStrategy, KillRuleStrategy killRuleStrategy, ConsecutiveSixStrategy consecutiveSixStrategy) {
		this.startStrategy = startStrategy;
		this.winStrategy = winStrategy;
		this.killRuleStrategy = killRuleStrategy;
		this.consecutiveSixStrategy = consecutiveSixStrategy;
	}
}


