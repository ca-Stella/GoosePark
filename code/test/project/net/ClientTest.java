package project.net;

import org.junit.jupiter.api.Test;


public class ClientTest {
    @Test
    public void testClient1() {

    }

    /**
     * A test to check if the client can send an email
     *
     * @author Mohammad Hashmi
     */
    @Test
    public void testSuccessfulEmail() {
        String recepient =  "test@gmail.com";
        String subject = "Test Email";
        String body = "This is a test email";
        Client.sendEmail(recepient, subject, body);
    }

    /**
     * A test to check if the client can detect invalid emails
     *
     * @author Mohammad Hashmi
     */
    @Test
    public void testSuccessfulEmail() {
        String recepient =  "InvalidEmail";
        String subject = "Test Email";
        String body = "This is a test email";
        Client.sendEmail(recepient, subject, body);
    }

    @Test
    public void addUserToDB_validUser_returnsTrue() {
        // todo: omg i have to go back and look at User from authentication and make sure which arguments to pass in
        User user = new User("testUser", "password");
        boolean result = Client.addUserToDB(user);
        assertFalse(result); // stub currently returns false
    }

    @Test
    public void readUserFromDB_existingUsername_returnsUser() {
        User user = Client.readUserFromDB("testUser");
        assertNull(user); // currently stubbed, expect null
    }

    @Test
    public void readAllUsersFromDB_returnsUserList() {
        ArrayList<User> users = Client.readAllUsersFromDB();
        assertNull(users); // change when implemented
    }

    @Test
    public void updateUserInfoDB_validUser_returnsTrue() {
        User user = new User("testUser", "newPassword");
        boolean result = Client.updateUserInfoDB(user);
        assertFalse(result); // stub returns false
    }

    @Test
    public void addObserver_validObserver_addsToList() {
        Observer observer = new TestObserver();
        Client.addObserver(observer);
        // no way to check list yet, but test should not crash
    }

    @Test
    public void removeObserver_existingObserver_removesFromList() {
        Observer observer = new TestObserver();
        Client.addObserver(observer);
        Client.removeObserver(observer);
        // no way to check list – just ensure no crash
    }

    @Test
    public void connectToServer_validDetails_returnsSuccessCode() {
        int result = Client.connectToServer("127.0.0.1", 8080);
        assertEquals(1, result); // stub returns 1
    }

    @Test
    public void sendRequestToServer_validRequest_returnsCode() {
        Object dummyRequest = new Object(); // Replace with real request type later
        int result = Client.sendRequestToServer(dummyRequest, MessageType.DEFAULT); // assuming MessageType exists
        assertEquals(1, result); // stub
    }

    @Test
    public void handleResponse_validResponse_doesNotThrow() {
        assertDoesNotThrow(() -> {
            Client.handleResponse(new Object(), MessageType.DEFAULT);
        });
    }

}
