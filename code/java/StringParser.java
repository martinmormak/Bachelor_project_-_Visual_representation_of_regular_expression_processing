public class StringParser {
	public static int parseString(String inputString){
		int length = inputString.length();
		int countParsedString = 0;
		Parser parser=new Parser();

		for (int i = 0; i < length; ) {
			String substring = inputString.substring(i);
			int idx = parser.parse(substring);

			if (idx != -1) {
				System.out.print("Next parsed string [" + (i + 1) + ";" + (i + idx) + "]: ");
				for (int x = 0; x < idx; x++) {
					System.out.print(substring.charAt(x));
				}
				System.out.println();
				countParsedString++;
				i = i + idx;
			} else {
				i = i + 1;
			}
			parser.setState(0);
		}
		return countParsedString;
	}
}