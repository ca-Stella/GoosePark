**Use case**: Interpret Incoming Package

**Iteration**: # 1, last modification: March 3 by Dipti

**Primary Actor**: Client

**Goal in context**: Enable client to interpret the contents of a package.


**Preconditions**:
1. The client is connected to a network and active on the game application.
2. The client is a


**Trigger**: The client detects an incoming package from the server.


**Scenario**:
1. The package is validated by the client and necessary data is extracted.
2. The extracted data is then validated for integrity and processed by the client.


**Post conditions**:
1. An acknowledgement packet is sent to the server, acknowledging that the client received the package.
2. An action is executed based on the received data, such as an updated display.

**Exceptions**:
1. If client did not receive package, the package will not be interpreted.
2. If the package is incomplete or corrupted, or any other processing errors occur, the client will re-request the package from the server.
3. If the package is from an unauthorized source, the client will disregard it.

**Priority**: Essential, this is vital from client/server communication

**When available**: When the client is connected to a network.

**Frequency of use**: High, when any client request is made.

**Channel to actor**: Network that client is connected to.

**Secondary actors**: Server, which sends the package.

**Channel to secondary actors**: Network that client is connected to.

**Open issues**:
1. How should the system handle repeatedly failed packages?
2. What security measures can be put in place to protect clients? 



