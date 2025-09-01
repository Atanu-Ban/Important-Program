
public class Count_Numbers {

		public static void main(String[] args) {
			String word = "programming";
			int count = 0;

			for (int i = 0; i < word.length(); ++i) {
				++count;
			}

			System.out.println("Number of characters: " + count);
		}
	}

