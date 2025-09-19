package org.example;

public class Login {

    private String username;

    private String password;

    private String cellNumber;

    private String firstName;

    private String lastName;




    // Constructor

    public Login(String username, String password, String cellNumber, String firstName, String lastName) {

        this.username = username;

        this.password = password;

        this.cellNumber = cellNumber;

        this.firstName = firstName;

        this.lastName = lastName;

    }




    // ---------- Check Methods ----------




    // Check if username contains underscore and <= 5 characters

    public boolean checkUserName() {

        return username.contains("_") && username.length() <= 5;

    }




    // Check password complexity

    public boolean checkPasswordComplexity() {

        boolean hasUpper = password.matches(".*[A-Z].*");

        boolean hasNumber = password.matches(".*[0-9].*");

        boolean hasSpecial = password.matches(".*[!@#$%^&*(),.?\":{}|<>].*");

        boolean longEnough = password.length() >= 8;




        return hasUpper && hasNumber && hasSpecial && longEnough;

    }




    // Check cellphone format (must start with +country code and <= 10 digits after)

    public boolean checkCellPhoneNumber() {

        return cellNumber.matches("^\\+\\d{1,3}\\d{1,10}$");

    }




    // ---------- Registration ----------

    public String registerUser() {

        if (!checkUserName()) {

            return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";

        }

        if (!checkPasswordComplexity()) {

            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";

        }

        if (!checkCellPhoneNumber()) {

            return "Cell phone number incorrectly formatted or does not contain international code.";

        }

        return "User registered successfully!";

    }




    // ---------- Login ----------

    public boolean loginUser(String enteredUsername, String enteredPassword) {

        return this.username.equals(enteredUsername) && this.password.equals(enteredPassword);

    }




    public String returnLoginStatus(String enteredUsername, String enteredPassword) {

        if (loginUser(enteredUsername, enteredPassword)) {

            return "Welcome " + firstName + " " + lastName + " it is great to see you again.";

        } else {

            return "Username or password incorrect, please try again.";

        }

    }

}

/*

Bibliography/Reference List

OpenAI. (2023). ChatGPT (Mar 14 version) [Large language model]. https://chat.openai.com/chat

        */