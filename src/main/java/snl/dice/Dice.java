package snl.dice;

import java.util.Random;

public final class Dice {
	private static final int FACES = 6;
	private static final Dice INSTANCE = new Dice();
	private final Random random;

	private Dice() {
		this.random = new Random();
	}

	public static Dice getInstance() {
		return INSTANCE;
	}

	public int roll() {
		return random.nextInt(FACES) + 1;
	}
}


