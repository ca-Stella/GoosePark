**Use case**: End Game

**Iteration**: #1, last modification: March 2 by *Tysen Meroniuk*

**Primary Actor**:  
System

**Goal in context**:  
The game concludes due to a win, draw, or forfeit, and the results are processed accordingly.

**Preconditions**:
- The game is in progress.
- A game-ending condition is met.

**Trigger**:
- A player is **checkmated**. 
- A player **forfeits** (see forfeit_use_case.md).
- The players agree to a **stalemate** (see offer_stalemate_use_case.md).
- A **forced stalemate** occurs (i.e., the player to move has no legal moves and is not in check).
- A draw is declared due to **insufficient material** or **threefold repetition**.

**Scenario**:
1. The system detects an end-game condition.
2. The winner (if applicable) is determined.
3. The game state is recorded and results are sent to the server.
4. Player statistics (if applicable) are updated.
5. The system displays the game results to both players.

**Post conditions**:
- The game session ends.
- The results are saved and displayed to players.

**Exceptions**:
1. **Opponent Disconnection** - If a player disconnects, the game must determine whether to wait, declare a forfeit, or resume later.

**Priority**: (**Essential**) The game must be able to conclude properly under all conditions.

**When available**:  
By end of demo 2

**Frequency of use**:  
Once per game.

**Channel to actor**:  
Automatic system process.

**Secondary actors**:
- Both players
- Server (stores results)

**Channel to secondary actors**:
- Results are displayed to both players.
- The server updates player records.

**Open issues**:
1. How should incomplete games be handled if a player disconnects?
