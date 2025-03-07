**Use case**: Change Gravity

**Iteration**: # 1, last modification: March 6 by Sudan Parke

**Primary Actor**:
Player.

**Goal in context**:
The gravity of the board changes and shifts all the pieces with it.

**Preconditions**:
It must be the player's turn.

**Trigger**:
The player has spun the slots and a direction has been given.

**Scenario**:
1. The slot machine has determined the direction.
2. One edge of the board will be highlighted indicating the direction the gravity will change to.
3. All the pieces on the board will then fall to that edge.
4. All following pieces will fall to that edge until another direction change occurs.

**Post conditions**:
The gravity had been reassigned to a different edge.

**Exceptions**:
None

**Priority**: 
**Low**. This is an extra feature to the game and is not required to play.

**When available**:
Third Iteration.

**Frequency of use**:
Occasionally, it will happen on a player's turn but has no use if pieces are not already placed.

**Channel to actor**:
Server will send the changed gravity to player's game client.

**Secondary actors**:
None.

**Channel to secondary actors**:
None.

**Open issues**:
1. How will the pieces fall, will they have an animation or will they just switch instantaneously?
2. Will the gravity change directions only once per use, or will there be an option for a combination of different gravity changes?
3. Should there be a limit to how many gravity changes you can have per game? If there's a limit it could add more strategy to the game.

