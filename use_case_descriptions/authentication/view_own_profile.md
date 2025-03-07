Use Case: View Own Profile  
Iteration: #1, last modification: March 3 by Youssef

Primary Actor: User

Goal in Context: Allow a logged-in user to view their own profile details, including personal information, game history, and statistics.

Preconditions:
- The user must be logged into their account.
- The platform must be online and accessible.
- The user profile must exist in the system.

Trigger:
- The user selects the "View Profile" option from the navigation menu or dashboard.

Scenario:
1. The user clicks on the "View Profile" option.
2. The system checks if the user is logged in.
3. The system validates the user's session by extending the "Login Validate" use case.
4. The system sends a request to retrieve the user's profile information.
5. The server processes the request and retrieves the user's profile data.
6. The system displays the user's profile, including:
    - Username
    - Email (if applicable)
    - Profile picture (if available)
    - Game statistics (e.g., total games played, wins, losses, ranking)
    - Match history
7. The user can review their profile details.

Postconditions:
- The user's profile details are successfully displayed.

Exceptions:
- User Not Logged In – If the user is not logged in, they are redirected to the login page.
- Profile Data Not Found – If the system cannot retrieve the profile, an error message is displayed.
- Server Error – If the server fails to fetch the data, the system displays a generic error message.

Priority: Moderate – This feature enhances the user experience but does not impact core functionality.

When Available:
- Anytime a logged-in user accesses the profile page.

Frequency of Use:
- Occasionally, when a user wants to check their statistics or update their profile information.

Channel to Actor:
- Through the user interface (dashboard, profile page).

Secondary Actors:
- Authentication Server (to verify user session).
- User Database (to fetch and display profile information).

Channel to Secondary Actors:
- API request from the client to the server (to retrieve profile data).
- Database queries from the server to the user database (to fetch stored profile details).

Open Issues:
- Should users be able to edit their profile from this page?
- Should the profile include additional details such as recent achievements or badges?
- Should the system cache profile data for faster loading?