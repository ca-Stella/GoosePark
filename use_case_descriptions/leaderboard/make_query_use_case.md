**Use case**: Make Query

**Iteration**: #1, last modification: March 3, 2025 by Yahya Asmara

**Primary Actor**:
Player

**Goal in context**:
To retrieve specific data from the server database for matchmaking and game-related information

**Preconditions**:
1. Player must be authenticated in the system
2. Server must be operational

**Trigger**:
Player initiates matchmaking or requests specific game information

**Scenario**:
1. Player initiates a data query through the matchmaking interface
2. System validates the player's request
3. System formulates a database query
4. System sends the query to the server
5. Server processes the query and retrieves requested data
6. Server returns the data to the system
7. System presents the requested information to the player

**Post conditions**:
1. Player receives the requested data
2. System uses the data for matchmaking or display purposes

**Exceptions**:
1. SERVER_UNAVAILABLE - System notifies player of connection issues and suggests retry
2. INVALID_QUERY - System logs error and informs player of the issue
3. TIMEOUT - System aborts query after threshold and recommends player retry

**Priority**: Essential. This functionality is critical for matchmaking and providing players with necessary game information.

**When available**: Always

**Frequency of use**:
Very high - occurs during matchmaking and when players access leaderboards or game statistics

**Channel to actor**:
Game user interface

**Secondary actors**:
Server

**Channel to secondary actors**:
Database connection, API calls

**Open issues**:
1. Determine query timeout thresholds
2. Implement caching strategy for frequently requested data
3. Establish query rate limiting to prevent server overload
