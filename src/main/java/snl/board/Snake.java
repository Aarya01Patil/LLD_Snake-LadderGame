package snl.board;

public class Snake implements BoardEntity {
	private final int head;
	private final int tail;

	public Snake(int head, int tail) {
		if (head <= tail) throw new IllegalArgumentException("Snake head must be above tail");
		this.head = head;
		this.tail = tail;
	}

	@Override
	public int getStart() {
		return head;
	}

	@Override
	public int getEnd() {
		return tail;
	}

	@Override
	public String getType() {
		return "SNAKE";
	}
}


