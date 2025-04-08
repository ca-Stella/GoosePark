package project.net;

import org.junit.jupiter.api.Test;
import project.data.authentication.User;
import project.*;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;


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
        String recipient =  "test@gmail.com";
        String subject = "Test Email";
        String body = "This is a test email";
        Client.sendEmail(recipient, subject, body);
    }

    /**
     * A test to check if the client can detect invalid emails
     *
     * @author Mohammad Hashmi
     */
    @Test
    public void testUnsuccessfulEmail() {
        String recipient =  "InvalidEmail";
        String subject = "Test Email";
        String body = "This is a test email";
        Client.sendEmail(recipient, subject, body);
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
        Object dummyRequest = new Object(); // todo: replave with real request type later
        int result = Client.sendRequestToServer(dummyRequest, MessageType.LOGIN);
        assertEquals(1, result); // stub
    }

    @Test
    public void handleResponse_validResponse_doesNotThrow() {
        assertDoesNotThrow(() -> {
            Client.handleResponse(new Object(), MessageType.DEFAULT);
        });
    }

}
