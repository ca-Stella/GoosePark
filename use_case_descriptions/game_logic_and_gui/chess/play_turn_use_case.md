**Use case**: Gamble a Pawn

**Iteration**: #1, last modification: March 2 by *Tysen Meroniuk*

**Primary Actor**:  
Player

**Goal in context**:  
The player spends a token to gamble on upgrading a pawn. If successful, they choose which piece the pawn becomes. If unsuccessful, the pawn is removed from the board.

**Preconditions**:
- The player has at least one token.
- The player has a pawn on the board.
- The game is in progress.
- It is the player's turn.

**Trigger**:
- The player selects the "Gamble a Pawn" action during their turn.

**Scenario**:
1. The player selects a pawn to gamble.
2. The system checks if the player has at least one token.
    - If **no token is available**, the action is denied.
3. The system randomly determines whether the gamble succeeds or fails.
    - **Success**: The player selects which piece the pawn transforms into.
    - **Failure**: The pawn is removed from the board.
4. The turn continues as normal (see play_turn_use_case.md).

**Post conditions**:
- If successful, the pawn is replaced with the chosen piece.
- If unsuccessful, the pawn is removed from play.
- The token is consumed regardless of outcome.

**Exceptions**:
1. **No Available Tokens** - If the player does not have a token, the action is not allowed.
2. **No Available Pawns** - If the player has no pawns left, the action is not available.
3. **Opponent Disconnection** - If the opponent disconnects before the gamble is resolved, the system must handle this scenario appropriately.

**Priority**: (**Moderate**) While not essential to standard chess, this is a core mechanic of the gambling variant.

**When available**:  
By end of demo 2

**Frequency of use**:  
Occasional, depending on the player's strategy and token availability.

**Channel to actor**:  
Chess game interface.

**Secondary actors**:
- Server (manages tokens and board updates)

**Channel to secondary actors**:
- The server processes the gambling result and updates the board accordingly.

**Open issues**:
1. What should the exact success rate be? Should it be fixed or influenced by game conditions?
2. Should players be able to gamble pawns in check?
3. Should players be limited in how often they can gamble per game?  
