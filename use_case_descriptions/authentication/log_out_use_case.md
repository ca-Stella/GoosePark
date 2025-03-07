Use Case: Player Log Out

Iteration: 1, last modification: March 2 by Youssef

Primary Actor: Player

Goal in Context: Enable registered users to securely log out of their accounts.

Preconditions:
- The player must be logged into their account.
- The platform must be operational.

Trigger:  
The player selects the "Log Out" option on the platform.

Scenario:
1. The player accesses the log-out option.
2. The player selects the log-out option.
3. The system validates the log-out request.
4. The system processes the log-out request.
5. The system terminates the player's session.
6. The player is redirected to the login or home page.

Postconditions:
- The player is successfully logged out.
- The session is fully terminated.
- Any sensitive session data is cleared.

Exceptions:
- The server is down.
- A network error occurs.

Priority:  
- High. Ensures account security.

When available:  
Always.

Frequency of use:  
- Frequently.

Channel to actor:  
- Through the user interface.

Secondary actors: None

Channel to secondary actors: N/A

Open Issues:
- Should users receive notifications when logged out from another device?
- Should automatic log-out be enforced after a period of inactivity?