package snl.strategy.impl;

import snl.strategy.KillRuleStrategy;

public class KillAllowed implements KillRuleStrategy {
	@Override
	public boolean isKillAllowed() { return true; }
}


