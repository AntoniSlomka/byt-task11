package ex6;

public class TicTacToe {
	private String board;

	public static final char EMPTY = '-';
	private static final int NO_MOVE = -1;

	private static final int[][] WINNING_LINES = {
			{ 0, 1, 2 }, { 3, 4, 5 }, { 6, 7, 8 },
			{ 0, 3, 6 }, { 1, 4, 7 }, { 2, 5, 8 },
			{ 0, 4, 8 }, { 2, 4, 6 }
	};

	public TicTacToe(String board) {
		this.board = board;
	}

	public TicTacToe(String board, int position, char player) {
		this(withMove(board, position, player));
	}

	public int suggestMove(char player) {
		int winningMove = findWinningMove(player);
		return winningMove != NO_MOVE ? winningMove : findFirstEmpty();
	}

	public TicTacToe makeMove(int position, char player) {
		return new TicTacToe(board, position, player);
	}

	public char winner() {
		for (int[] line : WINNING_LINES) {
			if (isWinningLine(line))
				return board.charAt(line[0]);
		}
		return EMPTY;
	}

	private int findWinningMove(char player) {
		for (int i = 0; i < 9; i++) {
			if (isEmpty(i) && makeMove(i, player).winner() == player)
				return i;
		}
		return NO_MOVE;
	}

	private int findFirstEmpty() {
		for (int i = 0; i < 9; i++) {
			if (isEmpty(i))
				return i;
		}
		return NO_MOVE;
	}

	private boolean isWinningLine(int[] line) {
		char first = board.charAt(line[0]);
		return first != EMPTY
				&& board.charAt(line[1]) == first
				&& board.charAt(line[2]) == first;
	}

	private boolean isEmpty(int position) {
		return board.charAt(position) == EMPTY;
	}

	private static String withMove(String board, int position, char player) {
		StringBuilder cells = new StringBuilder(board);
		cells.setCharAt(position, player);
		return cells.toString();
	}
}
