**Use case**: Send Chat Message

**Iteration**: # 2, last modification: March 3 by Nathan

**Primary Actor**: Player

**Goal in context**: Enable the player to send a chat message to their opponent during a game.

**Preconditions**: 
1. The player must have an account.
2. The player must be connected to the server.
3. The player must be in a game.

**Trigger**: The player decides to send a message to their opponent during a game.

**Scenario**:
1. A chat interface is displayed in-game, showing any previously exchanged messages between the player and the opponent during the current game.
2. The player types a message.
3. The player presses the "Send" button or hits enter on their keyboard.
4. The recipient receives the message.

**Post conditions**:
1. The in-game chat history for the two players will be updated to store the new messages.

**Exceptions**:
1. If the player disconnects before the message delivers, then the message will not be sent.
2. If the player is blocked by the opponent, then the message will not be sent.

**Priority**: Medium, this feature enhances user experience within the game, allowing players to communicate with other players of the game in real time.

**When available**: Any time the user is in a match.

**Frequency of use**: Regularly used.

**Channel to actor**: Through the user interface.

**Secondary actors**: Server.

**Channel to secondary actors**: Network connection.

**Open issues**:
1. How long does the game store messages for?
2. --



