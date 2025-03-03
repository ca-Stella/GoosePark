**Use case**: Offer Stalemate

**Iteration**: #1, last modification: March 2 by *Tysen Meroniuk*

**Primary Actor**:
Player

**Goal in context**:
The player offers a stalemate, and if the opponent accepts, the game ends in a draw.

**Preconditions**:
- The game is in progress.
- The player decides they want to offer a stalemate.

**Trigger**:
- The player selects the "Offer Stalemate" option.

**Scenario**:
1. The player selects the "Offer Stalemate" option.
2. A notification is sent to the opponent asking if they accept the stalemate.
3. The opponent can either accept or decline the offer.
4. If the opponent **accepts**, the game ends in a draw (see end_game_use_case.md).
5. If the opponent **declines**, the game continues as normal.

**Post conditions**:
- If accepted, the game ends in a draw, and the result is recorded (see end_game_use_case.md).
- If declined, the game continues with no changes.

**Exceptions**:
1. **Opponent Disconnection** - If the opponent disconnects before responding, the offer is automatically declined.
2. **Offer Spam Prevention** - Players may have a cooldown period before offering another stalemate to prevent spam.

**Priority**: (**Moderate**) Stalemate agreements are useful but not essential to core gameplay.

**When available**:
By end of demo 2

**Frequency of use**:
Occasional, typically in drawn positions.

**Channel to actor**:
Chess game interface.

**Secondary actors**:
- Opponent player
- Server (to process draw results)

**Channel to secondary actors**:
- The opponent receives a notification with the option to accept or decline.
- The server updates the game state if stalemate is accepted.

**Open issues**:
1. Should there be a limit on how often a stalemate offer can be sent?
2. Should players be allowed to offer a stalemate if they are clearly losing?
