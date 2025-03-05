Use Case: Reset Password

Iteration: 1, last modification: March 4 by Firas

Primary Actor: 

User (A registered player).

Goal in Context: 

Allow a registered (and verified) user to reset their password. 

Preconditions: 

- The user must be registered and have a verified account.
- The player must have access to their registered email (if resetting from the login screen).
- The player must be logged in (if resetting from profile settings).
- The server must be online. 

Trigger: 

- The user selects the "forgot password?" option on the login screen.
- The user selects the "reset password" option from their profile settings. 

Scenario: 

Scenario 1 (Resetting password via login page): 

- The user clicks on the "forget password" link on the login page.
- The user is prompted to enter their registered email.
- The user enters their email.
- The system sends a password reset link to the user's email.
- The user accesses the link and follows the instructions to reset their password. 
- If the password is valid, the system updates the user's password in the database. 
- The user gets a confirmation email that their password was reset. 
- The player can now log in using their new password.

Scenario 2 (Resetting password via profile settings):

- The user navigates to their profile settings. 
- The user selects the "reset password" option. 
- The user enters their new password and their current password for verification.
- The system validates both passwords. 
- If valid, the system updates the user's password in the database. 
- The user gets a confirmation email that their password was reset. 
- The player can now log in using their new password.

Postconditions:

- The user's password is updated in the database. 
- The user can now use the new password to log in.

Exceptions: 

- The user enters the incorrect email.
- The user attempts to reset their password after the reset link has expired.
- The user's new password is invalid.
- The user enters the incorrect "current password" when resetting via profile settings.
- The server is down. 

Priority: High. The ability to reset the password is critical for account security and user experience. 

When available: Always.

Frequency of use: Moderate. 

Channel to actor: User Interface. 

Secondary Actors: 

- Authentication server. 
- Database system. 

Channel to Secondary Actors: 

- Authentication Server: API requests.
- Database System: Authentication Server queries the database for credential verification.. 

Open Issues: 

- Should additional verification such as security questions be implemented ?
- How long should the password reset link remain valid ?



