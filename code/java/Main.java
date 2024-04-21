import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter your input string: ");
		String inputString = scanner.nextLine();
		inputString = inputString+"\n";

		int countParsedString = StringParser.parseString(inputString);

		if (countParsedString != 0) {
			System.out.println("I found " + countParsedString + " parsed strings from your input string.");
		} else {
			System.out.println("I didn't find any parsed strings from your input string.");
		}
	}
}