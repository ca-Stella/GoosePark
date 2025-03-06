<ins>**Use case: View leaderboard**</ins>\
**Iteration**: 1, last modification: March 4 by *Linus*\
**Primary Actor**: Player\
**Goal in context**: display the leaderboard of the selected game to the player.\
**Preconditions**: The player is in the main gui and selects the leaderboard button.\
**Trigger**: The player selects a game to view.\
**Scenario**:
1. Player selects a game to view the data of.
2. System queries server to get said data.
3. Player selects how they wish to sort the data.
4. System sort data as requested.
5. System displays said data to player.

**Post conditions**: The player can look at the leaderboard data.\
**Exceptions**:
1. EMPTY_DATA- There is no leaderboard data, display an error msg.

**Priority**: Low to medium, primary goal of the system can still function without.\
**When available**: When player is on main menu or in the leaderboard gui.\
**Frequency of use**: Rarely\
**Channel to actor**: Player’s computer through the user interface\
**Secondary actors**: Server Database\
**Channel to secondary actors**: Database query from server to access game profiles\
**Open issues**:
1. How much information on players should be shown?
2. Who is eligible to be shown?


<ins>**Use case: Start Matchmaking**</ins>\
**Iteration**: 1, last modification: March 4 by *Linus*\
**Primary Actor**: Player\
**Goal in context**: Enters player into the matchmaking queue for there secreted game.\
**Preconditions**: The player is in the matchmaking gui.\
**Trigger**: The player presses the start matchmaking button.\
**Scenario**:
1. Player selects a game to they want to enter matchmaking for.
2. Player presses the start matchmaking button.
3. Player is added to the matchmaking queue for their selected game.

**Post conditions**: The player is in the matchmaking queue for their selected game.\
**Exceptions**: None\
**Priority**: High, matchmaking can’t function without this ability.\
**When available**: When player is on main menu or in the matchmaking gui.\
**Frequency of use**: Frequently, whenever a player wants to play an online game using match making.\
**Channel to actor**: Through the user interface\
**Secondary actors**: Server\
**Channel to secondary actors**: Request from client to server\
**Open issues**:
1. Is there a timer for the gueue?
2. How do we arrange the queue for best matches?


<ins>**Use case: Find Match**</ins>\
**Iteration**: 1, last modification: March 4 by *Linus*\
**Primary Actor**: Player\
**Goal in context**: Find an opponent for the Player to play against and start the match between them.\
**Preconditions**: The player is in the matchmaking queue for a given game.\
**Trigger**:  The player is in the matchmaking queue for a given game.\
**Scenario**:
1. Player waits in the queue.
2. Query the server in an attempt to find a match.
3. If a match is found, notify both players and start the match.
4. Else broaden matchmaking criteria.

**Post conditions**: A new match is started.\
**Exceptions**:
1. TIME_OUT- There are no other people playing the selected game, after an amount of time kick the player form the queue and give error msg.

**Priority**: High, matchmaking can’t function without this ability.\
**When available**: When player is in the queue for a given game.\
**Frequency of use**: Frequently, whenever a player wants to play an online game using match making.\
**Channel to actor**: Find match user interface\
**Secondary actors**: Server\
**Channel to secondary actors**: Request from client to server\
**Open issues**: None


<ins>**Use case: Leave Queue**</ins>\
**Iteration**: 1, last modification: March 4 by *Hayden*\
**Primary Actor**: Player\
**Goal in context**: Remove player from queue with and returns player to main menu.\
**Preconditions**: The player is in the matchmaking queue for a given game.\
**Trigger**:  The player presses the leave queue button.\
**Scenario**:
1. Player is in the queue.
2. The player presses the leave queue button.
3. System tells the server that the player wants to leave the queue.
4. Player is removed from the queue.
5. Player is returned to the main menu.

**Post conditions**: Player is returned to main menu.\
**Exceptions**:
1. LEAVE_CONFLICT- A match is found by the server, before the player is notified but after the leave queue request has been made, force the player into the newly found match.

**Priority**: medium, while not necessary for matchmaking to function this is a fairly notable quality of life feature.\
**When available**: When player is in the queue for a given game.\
**Frequency of use**:somewhat rarely.\
**Channel to actor**: Find Match user interface\
**Secondary actors**: Server\
**Channel to secondary actors**: Request to queue on server from client\
**Open issues**: None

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

<ins>**Use case: Challenge Player**</ins>\
**Iteration**: 1 , last modification: March 4 by *Linus*\
**Primary Actor**: Player\
**Goal in context**: To allow a Player to challenge, a specific other player to play a game.\
**Preconditions**: Player is on main menu or matchmaking gui.\
**Trigger**:  Player presses the challenge player button.\
**Scenario**:
1. Player presses the challenge player button.
2. Player enters the Name of the Player they wish to challenge.
3. Player selects the game and settings they wish to challenge the other player to.
4. Player submits Challenge to server
5. Servery notifies the recipient of the challenge, and gives them the option to accept it.

**Post conditions**: Challenge is issued.\
**Exceptions**:
1. Entered Name is of a player that doesn't exist or is offline, give error msg to play issuing the challenge.
2. Entered Name is of a player who is currently in a game currently, give error msg to play issuing the challenge.

**Priority**: Medium high, well is use case is critical to the challenges, the feature of challenging other players isn’t as necessary to the overall software program, as the matchmaking queue, instead being more a bonus feature.\
**When available**: When on main menu of math making gui.\
**Frequency of use**: Somewhat Frequently, whenever a player wants to play against a specific other player.\
**Primary Actor**: Player\
**Channel to actor**: Find Match user interface\
**Secondary actors**: Server\
**Channel to secondary actors**: Database connection, request from client to server to other player\
**Open issues**:
1. Number of challenges that can be issued.

<ins>**Use case: Accept Challenge**</ins>\
**Iteration**: 1 , last modification: March 4 by *Hayden*\
**Primary Actor**: Player\
**Goal in context**: To allow a Player to accept a challenge given to them by another player.\
**Preconditions**: Player is not in a game.\
**Trigger**:  Player Receives a challenge from another player.\
**Scenario**:
1. Server informs Player of the challenge
2. Player either accepts, declines, or lets the challenge time out.
3. If the player accepts the challenge a new game is started, else they are returned to the main menu

**Post conditions**: New game is started, or player is sent back to main menu.\
**Exceptions**: None
**Priority**: Medium high, well is use case is critical to the challenges, the feature of challenging other players isn’t as necessary to the overall software program, as the matchmaking queue, instead being more a bonus feature.\
**When available**: When a challenge is received by another player..\
**Frequency of use**: Somewhat Frequently, whenever a player makes a valid challenge.\
**Primary Actor**: Player\
**Channel to actor**: Find match user interface\
**Secondary actors**: Server\
**Channel to secondary actors**: Database connection, request from server to client to server\
**Open issues**:
1. Deadline to accept challenge.

