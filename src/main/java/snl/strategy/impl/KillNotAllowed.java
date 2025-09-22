package snl.strategy.impl;

import snl.strategy.KillRuleStrategy;

public class KillNotAllowed implements KillRuleStrategy {
	@Override
	public boolean isKillAllowed() { return false; }
}


