package snl.strategy.impl;

import snl.strategy.StartStrategy;

public class StartOnAny implements StartStrategy {
	@Override
	public boolean canStart(int roll) { return roll >= 1; }
}


