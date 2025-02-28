**Use case**: Place piece

**Iteration**: # 1, last modification: February 27 by Fred Dilger

**Primary Actor**:
Player

**Goal in context**:
The player places a piece in one of the open slots.

**Preconditions**:
The chosen slot cannot already have a piece occupying that space.
It must be that player's turn.

**Trigger**:
The player clicks on (or drags a piece to) an open slot.

**Scenario**:
1. It is the player's turn.
2. The player clicks on an open slot.
3. A piece is placed in that slot and falls until it reaches the bottom of that column.

**Post conditions**:
A new piece has been added to the board and the board state is updated.

**Exceptions**:
1. INVALID_SLOT - the slot that the player has chosen is full of pieces.

**Priority**: Essential. You can't play connect4 without placing any pieces.

**When available**:
First iteration.

**Frequency of use**:
Very frequent, this is the core gameplay element of connect4.

**Channel to actor**:
The mouse.

**Secondary actors**:
None.

**Channel to secondary actors**:
None.

**Open issues**:
1. Implementing Drag and Drop might be more difficult than clicking a row
2. If the board is rotating how do we show which way the pieces will fall
3. How to implement gooses? Are the pieces geese?


