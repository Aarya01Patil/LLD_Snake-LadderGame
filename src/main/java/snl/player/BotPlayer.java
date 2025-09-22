package snl.player;

public class BotPlayer implements Player {
	private final String name;

	public BotPlayer(String name) {
		this.name = name;
	}

	@Override
	public String getName() {
		return name;
	}

	@Override
	public boolean isBot() {
		return true;
	}
}


