package Guessing_App_UCs;
import java.util.Scanner;

class GameController {
	public static boolean restartGame (Scanner scanner) {
		System.out.println("Do you want to play again? (yes/no) : ");
		return scanner.nextLine().equalsIgnoreCase("yes");
	}
}

public class UC6_Game_Restart_And_Exit {

	public static void main(String[] args) {

	}

}
