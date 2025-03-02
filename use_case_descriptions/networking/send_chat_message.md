**Use case**: Send Chat Message

**Iteration**: # 1, last modification: March 1 by Dipti
- description is still a work in progress

**Primary Actor**: Player


**Goal in context**: Enable  the player to send a chat message to another player.


**Preconditions**: 
1. The player must have an account.
2. The other player's account must be in the player's friends.
3. The player must be connected to a network.


**Trigger**: The player initiates the chat feature using the chat button. (are we having a chat button?)


**Scenario**:
1. A chat interface opens, showing any previously exchanged messages between the player and the intended recipient of the message.
2. The player types and sends a message.
3. The recipient receives the message.


**Post conditions**:
1. The chat history for the two player's will be updated to store the new messages.

**Exceptions**:
1. If the player disconnects before the message delivers, then the message will not be sent.
2. If the player is not friends with or blocked by the intended recipient, then the message will not be sent.

**Priority**: Medium, this feature enhances user experience within the game, allowing players to communicate with other players of the game in real time.


**When available**: Any time the user is active on the game application.


**Frequency of use**: Regularly used


**Channel to actor**: Through the user interface.

**Secondary actors**: Server(, to send the messages to recipient and store other messages ???)

**Channel to secondary actors**: (?)

**Open issues**:
1. How long does the game store messages for?
2. --



