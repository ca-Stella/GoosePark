**Use case**: Connect to network

**Iteration**: # 1, last modification: March 1 by Katie

**Primary Actor**:
Player who wants to establish a connection from client to server.

**Goal in context**:
Successfully connect a device to the network to access network resources and establish communication with the server.

**Preconditions**:
- The device must be powered on
- The user must have the necessary credentials (if authentication is required).

**Trigger**:
The user initiates a network connection manually or the device automatically attempts to connect to a known network.

**Scenario**:
1. The device attempts to establish a connection.
2. If the connection is successful, the user is notified, and network access is granted.
3. If the connection fails, an error message is displayed, and troubleshooting options may be suggested.

**Post conditions**:
1. Success: The device is connected to the network
2. Failure: The connection attempt fails, and the user is provided with troubleshooting steps.

**Exceptions**:
1. Network Unavailable – If the selected network is out of range or turned off, the user is notified.
2. Incorrect Credentials – If the user enters the wrong password, the system notifies them and prompts for re-entry.

**Priority**: Essential – This use case is critical for system functionality as network connectivity is required for various applications and services.

**When available**:
Anytime the device is operational and within range of a network.

**Frequency of use**:
Regularly used to connect players to the server network.

**Channel to actor**:
- Automatically upon device operation or through the Graphical User Interface (GUI) through network settings.

**Secondary actors**:
- System Network Manager – Handles network configuration and troubleshooting options.
- Server – Receives and processes client connection requests.

**Channel to secondary actors**:
- Support documentation or online help resources.

**Open issues**:
1. Providing better error diagnostics to help users troubleshoot network failures.



