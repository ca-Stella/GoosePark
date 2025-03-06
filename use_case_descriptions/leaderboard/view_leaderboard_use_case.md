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
**Channel to actor**: User interface\
**Secondary actors**: Server Database\
**Channel to secondary actors**: Database query from server to access game profiles\
**Open issues**:
1. How much information on players should be shown?
2. Who is eligible to be shown?