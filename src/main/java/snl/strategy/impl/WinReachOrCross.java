package snl.strategy.impl;

import snl.strategy.WinStrategy;

public class WinReachOrCross implements WinStrategy {
	@Override
	public boolean hasWon(int newPosition, int lastCell) { return newPosition >= lastCell; }
}


