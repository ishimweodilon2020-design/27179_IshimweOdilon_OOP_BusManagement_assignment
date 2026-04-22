package validator;

import java.util.regex.Pattern;

public class InputValidator {
    
    // Validate empty inputs
    public static boolean isEmpty(String input) {
        return input == null || input.trim().isEmpty();
    }
    
    // Validate positive number
    public static boolean isPositiveNumber(double number) {
        return number > 0;
    }
    
    public static boolean isPositiveNumber(int number) {
        return number > 0;
    }
    
    // Validate phone number format
    public static boolean isValidPhoneNumber(String phone) {
        if (isEmpty(phone)) return false;
        String phoneRegex = "^[\\+]?[(]?[0-9]{3}[)]?[-\\s\\.]?[0-9]{3}[-\\s\\.]?[0-9]{4,6}$";
        return Pattern.matches(phoneRegex, phone);
    }
    
    // Validate email format
    public static boolean isValidEmail(String email) {
        if (isEmpty(email)) return false;
        String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$";
        return Pattern.matches(emailRegex, email);
    }
    
    // Validate ID format
    public static boolean isValidId(String id) {
        if (isEmpty(id)) return false;
        return Pattern.matches("^[A-Za-z0-9-]+$", id);
    }
    
    // Validate bus type
    public static boolean isValidBusType(String type) {
        String[] validTypes = {"CityBus", "ExpressBus", "LuxuryBus", 
                               "SchoolBus", "TouristBus", "ElectricBus"};
        for (String validType : validTypes) {
            if (validType.equalsIgnoreCase(type)) {
                return true;
            }
        }
        return false;
    }
    
    // Get meaningful error messages
    public static String getErrorMessage(String field, String reason) {
        return "Error: " + field + " is " + reason + ". Please try again.";
    }
}