package com.kata.oceanexplorer.model;

public enum Direction {
	NORTH {
		@Override
		public Direction left() {
			return WEST;
		}

		@Override
		public Direction right() {
			return EAST;
		}

		@Override
		public int dx() {
			return 0;
		}

		@Override
		public int dy() {
			return 1;
		}
	},
	EAST {
		@Override
		public Direction left() {
			return NORTH;
		}

		@Override
		public Direction right() {
			return SOUTH;
		}

		@Override
		public int dx() {
			return 1;
		}

		@Override
		public int dy() {
			return 0;
		}
	},
	SOUTH {
		@Override
		public Direction left() {
			return EAST;
		}

		@Override
		public Direction right() {
			return WEST;
		}

		@Override
		public int dx() {
			return 0;
		}

		@Override
		public int dy() {
			return -1;
		}
	},
	WEST {
		@Override
		public Direction left() {
			return SOUTH;
		}

		@Override
		public Direction right() {
			return NORTH;
		}

		@Override
		public int dx() {
			return -1;
		}

		@Override
		public int dy() {
			return 0;
		}
	};

	public abstract Direction left();

	public abstract Direction right();

	/**
	 * Delta X for moving "forward" when facing this direction.
	 */
	public abstract int dx();

	/**
	 * Delta Y for moving "forward" when facing this direction.
	 */
	public abstract int dy();
}

