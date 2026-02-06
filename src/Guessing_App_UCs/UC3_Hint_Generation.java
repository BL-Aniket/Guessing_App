package Guessing_App_UCs;

class HintService {
	public static String generateHint(int target, int hintCount) {
		if (hintCount == 1) {
			return (target % 2 == 0) ? "Hint : Number is EVEN" : "Number is ODD";
		} else if (hintCount == 2) {
			return (target > 50) ? "Hint: Number is greater than 50" : "Number is 50 or less";
		}
		
		return "No More Hints Available";
	}
}

public class UC3_Hint_Generation {

	public static void main(String[] args) {
		HintService hintService = new HintService();

	}

}
