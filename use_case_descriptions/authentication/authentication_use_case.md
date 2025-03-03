Use Case: Player Registration

Iteration: 1, last modification: March 2 by Firas

Primary Actor: Player

Goal in Context: Enable a new user to create an account.

Preconditions: 

- The user must not already have an account. 
- The user must have a valid email address. 
- The platform must be online.

Trigger: The player initiates the registration process by selecting the "Register" option.

Scenario: 

- The player navigates to the Register page.
- The page prompts the user to enter a username, email, and password.
- The player enters the required input.
- The system validates the player's input.
- If validation is successful, the system creates a new player account.
- The system sends a confirmation email to the player. The user verifies their email. 
- The system confirms the email verification and activates the player's account.
- The player can log in and access their profile

Postconditions: 

- A new player account is created. 
- The player receives an email confirmation.
- The player can now log in.

Exceptions: 

- The player's username/email is already in use.
- The player's password is weak.
- Email verification is not completed.
- The server is down.
- There is a network error.

Priority: High, a player must be able to create an account.

When available: Always.

Frequency of use: Frequently. 

Channel to actor: Through the user interface.

Channel to secondary actors: 

Open issues: 

- Should CAPTCHA verification be implemented ?
- What happens if a player does not verify their email within a certain time frame ?

Use Case: Player Log in

Iteration: 1, last modification: March 2 by Firas

Primary Actor: Player

Goal in Context: Allow registered users to log into and access their player accounts.

Preconditions: 

- The player must have a registered and verified account.
- The platform must be online. 

Trigger: The player selects the "Log in" option on the platform.

Scenario: 

- The player navigates to the login page.
- The player is prompted to enter their email/user and password.
- The player enters and submits their credentials. 
- The system validates the entered credentials. 
- If the credentials are correct, the system grants the player access to their account and the player is redirected to the main dashboard.
- The system records the login.
- If the entered credentials are incorrect, the player is prompted to enter them again.

Postconditions: 

- The player is logged in.
- The player's session is started.

Exceptions: 

- The player's email/username are invalid.
- The player's password is incorrect.
- Multiple failed attempts. 
- The server is down. 
- There is a network error.

Priority: High. Essential for user access. 

When available: Always.

Frequency of use: Frequently.

Channel to actor: Through the user interface.

Channel to secondary actors: 

Open Issues: 

- Should multi-factor authentication be implemented ?
- Should users be notified of failed/successful login attempts.





