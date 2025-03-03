Use Case: User Registration

Iteration: #1, last modification: March 2 by Firas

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
- There is a network error.

Priority: High, a player must be able to create an account.

When available: First Iteration.

Frequency of use: Frequently. 

Channel to actor: Through the user interface.

Channel to secondary actors: 

Open issues: 

- Should CAPTCHA verification be implemented ?
- What happens if a player does not verify their email within a certain time frame ?

