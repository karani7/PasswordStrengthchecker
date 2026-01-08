import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.ArrayList;

public class PasswordStrengthChecker {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Password Strength Checker ===\n");
        System.out.print("Enter a password to check:");
        String password = scanner.nextLine();

        //Analyze the password
        PasswordAnalysis analysis = analyzePassword(password);

        displayResults(analysis);
        scanner.close();
    }

    //Analyze password and return detailed analysis
    public static PasswordAnalysis analyzePassword(String password){
        PasswordAnalysis analysis = new PasswordAnalysis();


        //Check length
        analysis.length = password.length();
        analysis.hasMinLength = password.length()>=8;
        analysis.hasGoodLength = password.length()>=12;

        //Check for uppercase letters
        analysis.hasUppercase = Pattern.compile("[A-Z]").matcher(password).find();

        //Check for lowercase letters
        analysis.hasLowercase = Pattern.compile("[a-z]").matcher(password).find();

        //Check for digits
        analysis.hasDigits =Pattern.compile("[0-9]").matcher(password).find();

        //Check for special symbols
        analysis.hasSymbols = Pattern.compile("[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?~`]").matcher(password).find();

        //Calculate strength level
        int score = 0;
        if (analysis.hasMinLength) score++;
        if(analysis.hasGoodLength ) score++;
        if(analysis.hasUppercase) score++;
        if(analysis.hasLowercase) score++;
        if (analysis.hasDigits) score++;
        if (analysis.hasSymbols) score++;

        //determine strength level
        if (score<=2){
            analysis.strength = "WEAK";

        }else if(score<=4){
            analysis.strength = "MEDIUM";

        }else{
            analysis.strength = "STRONG";
        }

        //Generate suggestions
        analysis.suggestions = generateSuggestions(analysis);

        return analysis;
    }

    //Generate improvements suggestions
    public static ArrayList<String> generateSuggestions(PasswordAnalysis analysis){
        ArrayList<String> suggestions = new ArrayList<>();

        if (!analysis.hasMinLength){
            suggestions.add("Use at least 8 characters(12+ recommended)");
        }else if(!analysis.hasGoodLength) {
            suggestions.add("Consider using 12 or more characters for better security");

        }
        if(!analysis.hasUppercase){
            suggestions.add("Add uppercase letters(A-Z)");
        }
        if (!analysis.hasLowercase){
            suggestions.add("Add lowercase letters(a-z)");
        }
        if (!analysis.hasDigits){
            suggestions.add("Add numbers(0-9)");
        }
        if (!analysis.hasSymbols){
            suggestions.add("Add special symbols (!@#$%^&*()_=- etc.)");
        }
         if (suggestions.isEmpty()){
             suggestions.add("Your password looks great! Keep it secure.");
         }
         return suggestions;
    }
    //Display the analysis results
    public static void displayResults(PasswordAnalysis analysis){
        System.out.println("\n--- Password Analysis ---");
        System.out.println("Length:"+ analysis.length +"characters");
        System.out.println("Has Uppercase:"+ (analysis.hasUppercase ? "✓": "✕"));
        System.out.println("Has Lowercase:"+ (analysis.hasLowercase ? "✓" : "✕"));
        System.out.println("Has Digits:"+ (analysis.hasDigits ? "✓" : "✕"));
        System.out.println("Has Symbols:" + (analysis.hasSymbols ? "✓" : "✕"));

        System.out.println("\n--- Strength Rating ---");
        String strengthColor = "";
        if (analysis.strength.equals("WEAK")){
            strengthColor = "🔴 ";
        }else if (analysis.strength.equals("Medium")){
            strengthColor ="🟡 ";
        }else{
            strengthColor = "🟢 ";
        }
        System.out.println(strengthColor + analysis.strength);

        System.out.println("\n--- Suggestions ---");
        for (String suggestions : analysis.suggestions){
            System.out.println("." + suggestions);
        }
    }
}
class PasswordAnalysis{
    int length;
    boolean hasMinLength;
    boolean hasGoodLength;
    boolean hasUppercase;
    boolean hasLowercase;
    boolean hasDigits;
    boolean hasSymbols;
    String strength;
    ArrayList<String> suggestions;
}