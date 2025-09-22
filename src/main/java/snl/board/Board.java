package snl.board;

import java.util.*;

public class Board {
	private final int size;
	private final int lastCell;
	private final Map<Integer, BoardEntity> startCellToEntity;
	private final Map<Integer, Integer> teleport; 

	public Board(int size, Collection<BoardEntity> entities) {
		if (size < 2) throw new IllegalArgumentException("Board size must be at least 2");
		this.size = size;
		this.lastCell = size * size;
		this.startCellToEntity = new HashMap<>();
		this.teleport = new HashMap<>();
		for (BoardEntity e : entities) {
			validateEntity(e);
			if (startCellToEntity.containsKey(e.getStart()))
				throw new IllegalArgumentException("Two entities start at cell " + e.getStart());
			startCellToEntity.put(e.getStart(), e);
			teleport.put(e.getStart(), e.getEnd());
		}
		validateNoCycles();
	}

	private void validateEntity(BoardEntity e) {
		if (e.getStart() <= 1 || e.getStart() >= lastCell)
			throw new IllegalArgumentException("Entity cannot start at first or last cell");
		if (e.getEnd() <= 1 || e.getEnd() >= lastCell)
			throw new IllegalArgumentException("Entity cannot end at first or last cell");
		if (e.getStart() == e.getEnd())
			throw new IllegalArgumentException("Entity start and end cannot be same");
		if (e instanceof Snake && e.getStart() < e.getEnd())
			throw new IllegalArgumentException("Snake must go down");
		if (e instanceof Ladder && e.getStart() > e.getEnd())
			throw new IllegalArgumentException("Ladder must go up");
	}

	private void validateNoCycles() {
		for (Integer start : teleport.keySet()) {
			Set<Integer> seen = new HashSet<>();
			Integer cur = start;
			while (teleport.containsKey(cur)) {
				if (!seen.add(cur)) {
					throw new IllegalArgumentException("Cycle detected in board entities");
				}
				cur = teleport.get(cur);
			}
		}
	}

	public int getSize() { return size; }
	public int getLastCell() { return lastCell; }

	public int resolveEntityEffect(int cell) {
		return teleport.getOrDefault(cell, cell);
	}

	public Optional<BoardEntity> getEntityAt(int cell) {
		return Optional.ofNullable(startCellToEntity.get(cell));
	}
}


