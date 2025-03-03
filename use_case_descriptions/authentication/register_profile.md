Use Case: Register Profile

Iteration: 1, last modification: March 3 by Youssef

Primary Actor: Player

Goal in Context: Allow a new user to create and register a profile on the platform.

Preconditions:
- The player must not already have a registered account.
- The player must provide a valid email address.
- The platform must be operational.

Trigger:  
The player selects the "Register" option on the platform.

Scenario:
1. The player navigates to the registration page.
2. The system prompts the player to enter a username, email, and password.
3. The player provides the required information.
4. The system validates the input.
5. If validation is successful, the system creates a new player profile.
6. The system sends a confirmation email to the player.
7. The player verifies their email address.
8. Upon successful email verification, the system activates the player’s account.
9. The player can now log in and access their profile.

Postconditions:
- A new player profile is successfully created.
- The player receives a confirmation email.
- The player can log in using their credentials.

Exceptions:
- The username or email is already in use.
- The password is too weak.
- The email verification is not completed.
- The server is down.
- A network error occurs.

Priority:  
High. Essential for allowing new players to join the platform.

When available:  
- Always.

Frequency of use:  
- Frequently.

Channel to actor:  
- Through the user interface.

Secondary actors: None

Channel to secondary actors: N/A

Open Issues:
- Should CAPTCHA verification be implemented to prevent bot registrations?
- What happens if the player does not verify their email within a specific timeframe?