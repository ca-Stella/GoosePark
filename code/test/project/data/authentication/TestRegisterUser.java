package project.data.authentication;

import org.junit.jupiter.api.Test;
import project.data.authentication.exceptions.*;

import java.util.Objects;

/**
 * Contains tests designed to check if methods in RegisterUser perform as expected
 *
 * @author Jason Duong
 */

public class TestRegisterUser {
    /**
     * Tests if RegisterUser.registerAccount() correctly creates a new user
     *
     * @author Jason Duong
     */
    @Test
    public void createNewUserSuccess() {
        try{
            User newUser = RegisterUser.registerAccount(INSERT_VALID_USERNAME, INSERT_VALID_EMAIL, INSERT_VALID_PASSWORD);
            if (Objects.equals(newUser.getUsername(), INSERT_VALID_USERNAME) && Objects.equals(newUser.getEmail(), INSERT_VALID_EMAIL) && Objects.equals(newUser.getPassword(), INSERT_VALID_PASSWORD)){//If the returned User object is created with all of the expected values
                assert true;
            }
            assert false;//Reaches here if at least one of the user's attributes is not what is expected
        } catch (RuntimeException e){
            assert false;//Not supposed to catch an exception
        }
    }

    /**
     * Tests if RegisterUser.registerAccount() correctly throws a UsernameIsInDatabaseException
     *
     * @author Jason Duong
     */
    @Test
    public void testUsernameIsInDatabaseException() {
        try {
            User existingUser = RegisterUser.registerAccount(INSERT_VALID_USERNAME, INSERT_VALID_EMAIL, INSERT_VALID_PASSWORD);
            User newUser = RegisterUser.registerAccount(INSERT_VALID_USERNAME, INSERT_VALID_EMAIL, INSERT_VALID_PASSWORD);
            assert false;//Reaches here if no exception was thrown
        } catch (UsernameIsInDatabaseException e){
            assert true;//Expected to throw this type of exception
        } catch (RuntimeException e){
            assert false;//Not supposed to catch any other exception
        }
    }

    /**
     * Tests if RegisterUser.registerAccount() correctly throws an EmailIsTakenException
     *
     * @author Jason Duong
     */
    @Test
    public void testEmailIsTakenException() {
        try {
            User existingUser = RegisterUser.registerAccount(INSERT_VALID_USERNAME, INSERT_VALID_EMAIL, INSERT_VALID_PASSWORD);
            User newUser = RegisterUser.registerAccount(INSERT_VALID_USERNAME, INSERT_VALID_EMAIL, INSERT_VALID_PASSWORD);
            assert false;//Reaches here if no exception was thrown
        } catch (EmailIsTakenException e){
            assert true;//Expected to throw this type of exception
        } catch (RuntimeException e){
            assert false;//Not supposed to catch any other exception
        }
    }

    /**
     * Tests if RegisterUser.registerAccount() correctly throws an InvalidPasswordException
     *
     * @author Jason Duong
     */
    @Test
    public void testInvalidPasswordException() {
        try {
            User newUser = RegisterUser.registerAccount(INSERT_VALID_USERNAME, INSERT_VALID_EMAIL, INSERT_INVALID_PASSWORD);
            assert false;//Reaches here if no exception was thrown
        } catch (InvalidPasswordException e){
            assert true;//Expected to throw this type of exception
        } catch (RuntimeException e){
            assert false;//Not supposed to catch any other exception
        }
    }

    /**
     * Tests if RegisterUser.registerAccount() correctly throws an InvalidPasswordException if the password is too short
     *
     * @author Jason Duong
     */
    @Test
    public void testPasswordTooShort() {
        try {
            User newUser = RegisterUser.registerAccount(INSERT_VALID_USERNAME, INSERT_VALID_EMAIL, INSERT_PASSWORD_TOO_SHORT);
            assert false;//Reaches here if no exception was thrown
        } catch (InvalidPasswordException e){
            assert true;//Expected to throw this type of exception
        } catch (RuntimeException e){
            assert false;//Not supposed to catch any other exception
        }
    }

    /**
     * Tests if RegisterUser.registerAccount() correctly throws an InvalidPasswordException if the password has no special characters
     *
     * @author Mohammad Hashmi
     */
    @Test
    public void testPasswordNoSpecialCharacters() {
        try {
            User newUser = RegisterUser.registerAccount(INSERT_VALID_USERNAME, INSERT_VALID_EMAIL, INSERT_PASSWORD_NO_SPECIAL_CHARACTERS);
            assert false;//Reaches here if no exception was thrown
        } catch (InvalidPasswordException e){
            assert true;//Expected to throw this type of exception
        } catch (RuntimeException e){
            assert false;//Not supposed to catch any other exception
        }
    }

    /**
     * Tests if RegisterUser.registerAccount() correctly throws an InvalidUsernameException
     *
     * @author Jason Duong
     */
    @Test
    public void testInvalidUsernameException() {
        try {
            User newUser = RegisterUser.registerAccount(INSERT_INVALID_USERNAME, INSERT_VALID_EMAIL, INSERT_VALID_PASSWORD);
            assert false;//Reaches here if no exception was thrown
        } catch (InvalidUsernameException e){
            assert true;//Expected to throw this type of exception
        } catch (RuntimeException e){
            assert false;//Not supposed to catch any other exception
        }
    }

    /**
     * Tests if RegisterUser.registerAccount() correctly throws an InvalidEmailException
     *
     * @author Jason Duong
     */
    @Test
    public void testInvalidUsernameException() {
        try {
            User newUser = RegisterUser.registerAccount(INSERT_INVALID_USERNAME, INSERT_INVALID_EMAIL, INSERT_VALID_PASSWORD);
            assert false;//Reaches here if no exception was thrown
        } catch (InvalidEmailException e){
            assert true;//Expected to throw this type of exception
        } catch (RuntimeException e){
            assert false;//Not supposed to catch any other exception
        }
    }
}
