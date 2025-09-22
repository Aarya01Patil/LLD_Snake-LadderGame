package snl.board;

import java.util.*;

public class BoardFactory {
	public static Board randomBoard(int n, int snakes, int ladders, long seed) {
		Random random = new Random(seed);
		int last = n * n;
		List<BoardEntity> entities = new ArrayList<>();
		Set<Integer> usedStarts = new HashSet<>();

		for (int i = 0; i < snakes; i++) {
			int head, tail;
			while (true) {
				head = 2 + random.nextInt(last - 2);
				tail = 2 + random.nextInt(last - 2);
				if (head > tail && head < last && tail > 1 && !usedStarts.contains(head)) break;
			}
			entities.add(new Snake(head, tail));
			usedStarts.add(head);
		}

		for (int i = 0; i < ladders; i++) {
			int bottom, top;
			while (true) {
				bottom = 2 + random.nextInt(last - 2);
				top = 2 + random.nextInt(last - 2);
				if (bottom < top && top < last && bottom > 1 && !usedStarts.contains(bottom)) break;
			}
			entities.add(new Ladder(bottom, top));
			usedStarts.add(bottom);
		}

		return new Board(n, entities);
	}
}


