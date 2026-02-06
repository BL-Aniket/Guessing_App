package Guessing_App_UCs;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.FileWriter;

class StorageService {
	public static void SaveResult (String player, int attempts, boolean win) {
		try (BufferedWriter writer = new BufferedWriter(new FileWriter("game-results.txt", true))) {
				writer.write("Player: " + player + ", Attempts: " + attempts + ", Result: " + (win ? "WIN" : "LOSE"));
				
				writer.newLine();
			}
		 catch (IOException e) {
			System.out.println("Unable to save game result.");
	}
}

public class UC5_Game_Result_Storage {

	public static void main(String[] args) {
		
	}

}

}
