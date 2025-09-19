import org.example.Login;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;




public class LoginTest {




    // ---------- assertEquals Tests ---------- 

    @Test

    public void testCorrectUsernameMessage() {

        Login user = new Login("kyl_1", "Ch&&sec@ke99!", "+27838968976", "Kyle", "Smith");

        assertTrue(user.checkUserName());

    }




    @Test

    public void testIncorrectUsernameMessage() {

        Login user = new Login("kyle!!!!!!!", "Ch&&sec@ke99!", "+27838968976", "Kyle", "Smith");
        assertFalse(user.checkUserName());

    }




    @Test

    public void testCorrectPasswordMessage() {

        Login user = new Login("kyl_1", "Ch&&sec@ke99!", "+27838968976", "Kyle", "Smith");

        assertTrue(user.checkPasswordComplexity());

}

    @Test

public void testIncorrectPasswordMessage(){
        Login user = new Login("kyl_1", "password", "+27838968976", "Kyle", "Smith");
    }

    @Test
    public void testCorrectCellphoneNumberMessage() {
        Login user =  new Login("kyl_1", "password", "+27838968976", "Kyle", "Smith");
    }

    @Test
    public void testIncorrectCellphoneNumberMessage() {
        Login user =  new Login("kyl_1", "password", "08966553", "Kyle", "Smith");

    }
}


/*

Bibliography/Reference List

OpenAI. (2023). ChatGPT (Mar 14 version) [Large language model]. https://chat.openai.com/chat

        */