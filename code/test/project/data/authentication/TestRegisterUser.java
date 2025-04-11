package project.data.authentication;

import org.junit.jupiter.api.Test;
import project.data.authentication.exceptions.*;

import java.util.ArrayList;
import java.util.Objects;

/**
 * Contains tests designed to check if methods in RegisterUser perform as expected
 *
 * @author Jason Duong, Nick Holt
 */

public class TestRegisterUser {
    /**
     * Tests if RegisterUser.registerAccount() correctly creates a new user
     *
     * @author Nick Holt
     */
    @Test
    public void createNewUserSuccess() {
        try{
            User newUser = RegisterUser.registerAccount("spiderman", "peterparker@hotmail.com", "$!@#$%^");
            Database.deleteUserFromDB(newUser.getUserID());

            if (Objects.equals(newUser.getUsername(), "spiderman") && Objects.equals(newUser.getEmail(), "peterparker@hotmail.com") && PasswordUtility.verifyPassword("$!@#$%^",newUser.getPassword())){//If the returned User object is created with all of the expected values
                assert true;
            }else
                assert false;//Reaches here if at least one of the user's attributes is not what is expected
        } catch (RuntimeException e){
            System.out.println(e.toString());
            assert false;//Not supposed to catch an exception
        }
    }



    /**
     * Tests if RegisterUser.registerAccount() correctly throws an EmailIsTakenException
     *
     * @author Jason Duong
     */

    @Test
    public void testEmailIsInDatabaseException() {

        try {
            User existingUser = RegisterUser.registerAccount("Snoopy11", "charliebrown@hotmail.com", "12345!6");
            User newUser = RegisterUser.registerAccount("Woodstalk14", "charliebrown@hotmail.com", "12345!67");
            Database.deleteUserFromDB(existingUser.getUserID());
            Database.deleteUserFromDB(newUser.getUserID());
            assert false;//Reaches here if no exception was thrown
        } catch (EmailIsTakenException e){
            assert true;//Expected to throw this type of exception
        } catch (RuntimeException e){
            System.out.println(e.toString());
            assert false;//Not supposed to catch any other exception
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
            User existingUser = RegisterUser.registerAccount("gibbysbff", "peanutbutter@hotmail.com", "12345!6");
            User newUser = RegisterUser.registerAccount("gibbysbff", "doublechunkchocolatecookie@hotmail.com", "12345!67");
            Database.deleteUserFromDB(existingUser.getUserID());
            Database.deleteUserFromDB(newUser.getUserID());
            assert false;//Reaches here if no exception was thrown
        } catch (UsernameIsInDatabaseException e){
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
            User newUser = RegisterUser.registerAccount("abcdefghijk", "jeffbezos@outlook.com", "n0tg1bby");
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
            User newUser = RegisterUser.registerAccount("juliojulio", "julio@julio.julio", "g|bby");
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
            User newUser = RegisterUser.registerAccount("hguehb", "billgates@gmail.com", "juuujuujuuulio1234567890987654321");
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
            User newUser = RegisterUser.registerAccount("       e  ", "INSERT_VALID_EMAIL@EMAIL.COM", "VALID_PASSWORD");
            assert false;//Reaches here if no exception was thrown
        } catch (InvalidUsernameException e){
            assert true;//Expected to throw this type of exception
        } catch (RuntimeException e){
            assert false;//Not supposed to catch any other exception
        }
    }
    /**
     * Tests if RegisterUser.registerAccount() correctly throws an InvalidUsernameException
     *
     * @author Nick Holt
     */
    @Test
    public void testInvalidUsernameExceptionTooLong() {
        try {
            User newUser = RegisterUser.registerAccount("avgvfgvaghvfgavfgjvgavfghjasvgfv", "INSERT_VALID_EMAIL@EMAIL.COM", "VALID_PASSWORD");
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
    public void testInvalidEmailException() {
        try {
            User newUser = RegisterUser.registerAccount("aiwhfiu", "uhweifuhwehf", "oisejoisje^^^");
            assert false;//Reaches here if no exception was thrown
        } catch (InvalidEmailException e){
            assert true;//Expected to throw this type of exception
        } catch (RuntimeException e){
            assert false;//Not supposed to catch any other exception
        }
    }
}
