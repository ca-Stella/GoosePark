**Use case**: Check Token Balance

**Iteration**: #1, last modification: March 2 by *Tysen Meroniuk*

**Primary Actor**:  
System

**Goal in context**:  
The system verifies whether the player has at least one token before allowing them to gamble a pawn.

**Preconditions**:
- The game is in progress.
- The player is attempting to gamble a pawn.

**Trigger**:
- The player selects the "Gamble a Pawn" option.

**Scenario**:
1. The player attempts to gamble a pawn.
2. The system checks the player’s current token balance.
3. If the player has at least one token, the action is allowed to proceed.
4. If the player does not have a token, the action is denied.

**Post conditions**:
- If the player has enough tokens, they proceed with gambling the pawn.
- If the player does not have enough tokens, they are informed that the action is not allowed.

**Exceptions**:
1. **Insufficient Tokens** - If the player does not have a token, the action is denied.

**Priority**: (**Moderate**) Ensuring token-based actions function correctly is important for game mechanics like gambling.

**When available**:  
By end of demo 2

**Frequency of use**:  
Every time the player attempts to gamble a pawn.

**Channel to actor**:  
Automatic client-side check.

**Secondary actors**:  
None (all processing is done client-side).

**Channel to secondary actors**:  
N/A

**Open issues**:
1. Should the game notify the player when they earn a token?
2. Should there be a UI indicator displaying token count at all times?  
