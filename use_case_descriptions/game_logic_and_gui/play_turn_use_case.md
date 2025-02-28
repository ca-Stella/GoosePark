**Use case**: Play turn

**Iteration**: # 1, last modification: February 29 by *NAME*

**Primary Actor**:
Player

**Goal in context**:
The player takes an action on their turn that result in a change of the game state.

**Preconditions**:
It must be the player's turn.

**Trigger**:
This is dependent on the action that the player is taking.

**Scenario**:
1. It is the player's turn.
2. The player's plays their turn.
3. The board game is checked for a win condition.
4. The player's turn is ended.

**Post conditions**:

**Exceptions**:
None.

**Priority**: Essential. A player must be able to take an action to advance the game.

**When available**:
First Iteration

**Frequency of use**:
Very frequent. This happens every turn.

**Channel to actor**:
Dependant on the action, but likely the mouse or keyboard.

**Secondary actors**:
None.

**Channel to secondary actors**:
None.

**Open issues**:
1. How do we know when it's time for the player to play their turn?
2. Can the player take multiple actions? If so how will that be handles vs when a player can only take one action.

