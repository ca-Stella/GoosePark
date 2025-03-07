**Use case**: Interpret Incoming Package

**Iteration**: # 2, last modification: March 4 by Erica

**Primary Actor**: Client

**Goal in context**: Enable client to interpret the contents of an incoming packets from the server.


**Preconditions**:
1. The client is active on the game application and connected to a network.

**Trigger**: The client detects an incoming packet from the server.


**Scenario**:
1. The packet is validated by the client 
2. Once validated, the data in the packet is extracted
3. The extracted data is then validated for integrity and processed by the client.


**Post conditions**:
1. An acknowledgement packet is sent to the server, acknowledging that the client received the packet.
2. An action is executed based on the received data, such as an updated display.

**Exceptions**:
1. If client did not receive the packet, there will be no data to interpret.
2. If the packet is incomplete, corrupted, or any other processing errors occur, the client will re-request the packet from the server.
3. If the packet is from an unauthorized source, the client will ignore it.

**Priority**: Essential, this is vital for the client/server communication

**When available**: When the client is connected to a network.

**Frequency of use**: High, when the server sends a response to the client

**Channel to actor**: Network that client is connected to.

**Secondary actors**: Server, which sends the packet.

**Channel to secondary actors**: Network that client is connected to.

**Open issues**:
1. How should the system handle repeatedly lost or corrupted packets?
2. What security measures can be put in place to protect clients? 



