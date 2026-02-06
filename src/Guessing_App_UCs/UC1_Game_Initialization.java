package Guessing_App_UCs;
import java.util.Random;
import java.util.Scanner;

class GameConfig {
	private final int MIN = 1;
	
	private final int MAX = 100;
	
	private final int MAX_ATTEMPTS = 7;
	
	private final int MAX_HINTS = 3;
	
	int targetNumber;
	
	public GameConfig () {
		Random random = new Random();
		this.targetNumber = random.nextInt(MAX - MIN + 1) + MIN;
	}
	
	public int getTargetNumber() {
		return targetNumber;
	}
	 
	public int getMaxAttempts() {
		return MAX_ATTEMPTS;
	}
	
	public int getMaxHints() {
		return MAX_HINTS;
	}
	
	public void showRules() {
		System.out.println("Guess a number between " + MIN +" and " + MAX);
		System.out.println("You have " + MAX_ATTEMPTS + " attempts.");
		System.out.println("Hints will be provided after wrong guesses.\n");
	}
	
}

public class UC1_Game_Initialization {

	public static void main(String[] args) throws InvalidInputException {
		GameConfig gameConfig = new GameConfig();
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("===========================");
		System.out.println("Welcome to the Guessing App");
		System.out.println("===========================");
		
		gameConfig.showRules();
		
		boolean restart = false;
		
		do {
			System.out.println("Enter Player Name : ");
			String player = sc.nextLine();
			
			
			int attempts = 0;
			
			boolean win = false;
			
			while (attempts < gameConfig.getMaxAttempts()) {
				System.out.println("Enter your guess : ");
				int guess = ValidationService.validateInput(sc.nextLine());
				attempts++;
				
				String result = GuessValidator.validateGuess(guess, gameConfig.targetNumber);
	            
	            int hintCount = attempts;
	            
	            if (!"CORRECT".equals(result) && hintCount <= gameConfig.getMaxHints()) {            	
	                String hint = HintService.generateHint(gameConfig.targetNumber, hintCount++);
	            	System.out.println(hint);	
	            	hintCount++;
	            } 			
				System.out.println(result);
				
				if("CORRECT".equals(result)) {
					win = true;
					break;
				}
			}
			
			StorageService.SaveResult(player, attempts, win);
			
			restart = GameController.restartGame(sc);
			
		} while (restart);
		
		

	}

}
