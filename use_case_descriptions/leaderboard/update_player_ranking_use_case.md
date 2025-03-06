**Use case**: Update Player Ranking

**Iteration**: 1, last modification: March 3, 2025 by Yahya Asmara

**Primary Actor**:
Player

**Goal in context**:
To update a player's ranking in the leaderboard based on game results

**Preconditions**:
1. Player must have completed a game
2. Player must have a valid account in the system

**Trigger**:
Game Played event

**Scenario**:
1. System receives notification that a game has been completed
2. System retrieves the game results and player information
3. System calculates new ranking based on game outcome
4. System updates the player's ranking in the database
5. System refreshes the leaderboard with the updated ranking
6. Player is notified of their new ranking

**Post conditions**:
1. Player's ranking is updated in the database
2. Leaderboard reflects the player's new ranking
3. Player can view their updated position on the leaderboard

**Exceptions**:
1. GAME_DATA_INVALID - If game data cannot be verified, ranking is not updated and an error is logged
2. DATABASE_UNAVAILABLE - System retries update operation and notifies admin if persistent
3. RANKING_CALCULATION_ERROR - System maintains previous ranking and logs error

**Priority**: High. Player rankings are essential for competitive gameplay and player engagement.

**When available**: Always

**Frequency of use**:
High - occurs after every completed game

**Channel to actor**:
Game user interface, notification system

**Secondary actors**:
Server

**Channel to secondary actors**:
Database connection, API calls

**Open issues**:
1. Define specific ranking algorithm parameters
2. Determine if special events should have different ranking weights
3. Consider ranking decay for inactive players