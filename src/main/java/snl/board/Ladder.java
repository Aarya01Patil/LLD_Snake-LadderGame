package snl.board;

public class Ladder implements BoardEntity {
	private final int bottom;
	private final int top;

	public Ladder(int bottom, int top) {
		if (bottom >= top) throw new IllegalArgumentException("Ladder bottom must be below top");
		this.bottom = bottom;
		this.top = top;
	}

	@Override
	public int getStart() {
		return bottom;
	}

	@Override
	public int getEnd() {
		return top;
	}

	@Override
	public String getType() {
		return "LADDER";
	}
}


