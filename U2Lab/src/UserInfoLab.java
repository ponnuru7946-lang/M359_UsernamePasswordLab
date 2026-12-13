import java.util.Scanner;

public class UserInfoLab {
    public static void main(String[] args) {
        // Part 1
        // Create a Scanner for keyboard input
        // Ask the user to enter their first and last name and pass these
        // values to the generateUsername method and save the returned result.
        Scanner kb = new Scanner(System.in);
        System.out.println("Please enter your first name: ");
        String firstName = kb.nextLine();
        System.out.println("Please enter your last name: ");
        String lastName = kb.nextLine();
        String username = generateUsername(firstName, lastName);
        System.out.println("Username : " + username);
        System.out.println("Please enter a password: ");
        String password = kb.nextLine();
        if(!validatePassword(password)){
            return;
        }
        System.out.println("Enter Credit Card Number: ");
        String number = kb.nextLine();
        String masked = maskCreditCard(number);
        if(!masked.equals("")) {
            System.out.println("Final Details: ");
            System.out.println("Username:    " + username);
            System.out.println("Credit Card: " + masked);
        }






    }







        // Part 2
        // Ask the user to enter a password and pass this value to the validatePassword method.
        // The validatePassword method will check if the password meets the criteria:

        // Part 3
        // If the user entered a valid password in step 2, then ask the user to enter their
        // credit card number and pass this value to the maskCreditCard method.

        // Part 4
        // If the user entered a valid password AND valid credit card number, display the output
        // as shown in the demo video
        // https://drive.google.com/file/d/1sMOw5wkOgSfuUcvQhFyZ5flnv_d9qQd3/view?usp=sharing

    /**
     * Generates a username using the first three letters of the user's
     * first and last names, converted to lowercase.
     *
     * @param firstName the user's first name
     * @param lastName the user's last name
     * @return the generated username
     */

    public static String generateUsername(String firstName, String lastName) {
        String username = "";
        if (firstName.length() >= 3 && lastName.length() >= 3) {
            username = firstName.substring(0, 3) + lastName.substring(0, 3);
        } else if (firstName.length() >= 3 && lastName.length() < 3) {
            username = firstName.substring(0, 3) + lastName;
        } else if (firstName.length() < 3 && lastName.length() >= 3) {
            username = firstName + lastName.substring(0, 3);
        } else {
            username = firstName + lastName;
        }
       username = username.toLowerCase();
        return username;

    }
    /**
     * Checks whether the password meets the required criteria:
     * at least 8 characters, one uppercase letter, and one digit.
     *
     * @param password the password being checked
     * @return true if the password is valid; false otherwise
     */
    public static boolean validatePassword(String password){
        boolean valid = true;
        int count = 0;
        int track = 0;
        if (password.length() < 8){
            valid = false;
            System.out.println("Invalid, Too short");
        }
        for (int n = 0; n < password.length(); n++){
            if ((password.substring(n,n+1)).equals((password.substring(n,n+1)).toUpperCase())
            && ((password.substring(n,n+1)).compareTo("A") >= 0) &&
                    ((password.substring(n,n+1)).compareTo("Z") <= 0)) {
                count++;
            }

        }
        if (count < 1){
            valid = false;
            System.out.println("Invalid, No Capital Letters");
        }
        if (containsDigit(password) == false){
            valid = false;
            System.out.println("Invalid, No Digits");
        }
        if (valid){
            System.out.println("Valid Password. Checking Credit Card");
        }
        else{
            System.out.println("You must enter a valid password before entering a Credit Card");
        }
        return valid;



    }
    /**
     * Validates a 16-digit credit card number and masks its first
     * 12 digits if it is valid.
     *
     * @param creditCardNumber the credit card number to validate and mask
     * @return the masked credit card number, or an empty string if invalid
     */
    public static String maskCreditCard(String creditCardNumber) {

        if (creditCardNumber.length() != 16 || !allDigits(creditCardNumber)) {
            System.out.println("Invalid Credit Card Number");
            return "";
        }



             String masked = "**** **** **** " + creditCardNumber.substring(12);

            return masked;
        }




    /**
     * This method verifies that the string contains at least one numeric digit
     *
     * @param str The string to check
     * @return true or false if a digit is present
     */
    public static boolean containsDigit(String str) {
        char[] chars = str.toCharArray();
        for (char c : chars) {
            if (Character.isDigit(c))
                return true;
        }
        return false;
    }

    /**
     * Checks if the entire String is all numerical
     *
     * @param str The string to check
     * @return true or false if the string is ALL digits
     */
    public static boolean allDigits(String str) {
        char[] chars = str.toCharArray();
        for (char c : chars) {
            if (!Character.isDigit(c))
                return false;
        }
        return true;
    }
    }



