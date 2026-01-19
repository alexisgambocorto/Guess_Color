import java.util.Random;
import java.util.Scanner;

public class guessFavoriteColor_B
{
	private final String[] colors = {"blue", "brown", "green",
							"magenta", "orange", "pink",
							"purple", "red", "yellow"};
	private final int INVALID_CHOICE = -1;
	private int favColorIdx;
	private Random randGenerator;
	private Scanner scanInput;

	public static void main(String[] args)
	{
		guessFavoriteColor_B guess = new guessFavoriteColor_B();
		guess.play();
	}

	private guessFavoriteColor_B()
	{
		randGenerator = new Random();
		scanInput = new Scanner(System.in);
	}

	//purpose: Plays the color guessing game.
	//assumptions: randGenerator object exists.
	//inputs: None.
	//outputs: Displays messages as the game is played.
	private void play()
	{
		System.out.println("Start playing 'guess computer's favorite color' ...\n");

		favColorIdx = Math.abs(randGenerator.nextInt()) % colors.length;
		int guessColorIdx = -1;
		int nbrGuesses = 0;
		do
		{
			//Display list of colors
			System.out.println("Enter a number corresponding to a color as your next guess ...");
			for (int idx=0; idx < colors.length; idx++)
				System.out.println(Integer.toString(idx) + "\t" + colors[idx]);
			//Obtain color guess from user
			guessColorIdx = INVALID_CHOICE;
			while (guessColorIdx < 0 || guessColorIdx >= colors.length)
			{
				System.out.print("Next guess: ");
				String inputStr = scanInput.nextLine();
				try
				{
					guessColorIdx = Integer.valueOf(inputStr);
				}
				catch (Exception ex)
				{
					guessColorIdx = INVALID_CHOICE;
				}
				if (guessColorIdx < 0 || guessColorIdx >= colors.length)
					System.out.println("Invalid guess, try again ...");
			}
			nbrGuesses++;
		} while (guessColorIdx != favColorIdx);

		System.out.println("\nIt took you " + Integer.toString(nbrGuesses) + " guesses to guess the computer's favorite color.");
	}
}
