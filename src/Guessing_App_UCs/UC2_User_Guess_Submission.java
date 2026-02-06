package Guessing_App_UCs;

class GuessValidator {
	public static String validateGuess (int guess, int target) {
		if(guess == target) {
			return "CORRECT";
		} else if (guess < target) {
			return "LOW";
		}
		return "HIGH";
	}
}

public class UC2_User_Guess_Submission {

	public static void main(String[] args) {
		GuessValidator guessValidator = new GuessValidator();
	}

}
