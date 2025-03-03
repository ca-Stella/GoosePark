**Use case**: Check Valid Amount of Pawns

**Iteration**: #1, last modification: March 2 by *Tysen Meroniuk*

**Primary Actor**:  
System

**Goal in context**:  
The system verifies whether a player has a valid number of pawns before allowing them to **Gamble a Pawn**.

**Preconditions**:
- The game is in progress.
- The player is attempting to **Gamble a Pawn**.

**Trigger**:
- The player selects the "Gamble a Pawn" option.

**Scenario**:
1. The player attempts to **Gamble a Pawn**.
2. The system counts the number of pawns the player currently has.
3. If the player has at least one valid pawn, the action is allowed.
4. If the player has no valid pawns, the action is denied.
5. Whether the gamble **succeeds or fails, the player’s turn ends**.

**Post conditions**:
- The system confirms whether the player can proceed with **Gamble a Pawn** based on pawn availability.
- If the action is performed, the turn ends.

**Exceptions**:
1. **No Pawns Available** - If the player has no pawns, the action is denied.
2. **Pawn is Needed for Check Safety** - If gambling a pawn would leave the player in check, the action is denied and returns to play turn.

**Priority**: (**Moderate**) Ensuring a valid pawn count is important for game mechanics like gambling.

**When available**:  
By end of demo 2

**Frequency of use**:  
Every time the player attempts to **Gamble a Pawn**.

**Channel to actor**:  
Automatic system check.

**Secondary actors**:
- Player (if action is denied)

**Channel to secondary actors**:
- The system verifies pawn count before allowing the action.

**Open issues**:
1. Should there be a visual indicator showing the number of pawns before attempting a gamble?
2. How should edge cases (e.g., pawn promotion changing the count) be handled?
3. Should the player receive a confirmation before gambling a pawn, since it ends their turn?  
