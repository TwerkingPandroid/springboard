package DynamicProgramming.Assignment1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class Tester {
    
    static int count=0;
    
    public static void findWordSegments(List<String> wordsList, String inputString) {
       // Convert the list to a Set for efficient O(1) average time lookups
       Set<String> wordSet = new HashSet<>(wordsList);
       int n = inputString.length();
       
       // dp[i] will store the number of ways to segment the prefix of the string of length i
       int[] dp = new int[n + 1];
       
       // Base case: An empty string has one way to be segmented (by choosing no words)
       dp[0] = 1;
       
       // Iterate from 1 to the length of the string
       for (int i = 1; i <= n; i++) {
           // Check all possible prefixes ending at i
           for (int j = 0; j < i; j++) {
               // If the substring from j to i is a word in our list
               // and the prefix ending at j is also segmentable
               if (dp[j] > 0 && wordSet.contains(inputString.substring(j, i))) {
                   // Add the number of ways the prefix (dp[j]) can be formed
                   dp[i] += dp[j];
               }
           }
       }
       
       // The final value in dp[n] is the total number of ways to segment the whole string
       count = dp[n];
    }

	public static void main(String[] args){
	    List<String> wordsList = new ArrayList<String>();
	    wordsList.add("i");
	    wordsList.add("like");
	    wordsList.add("pizza");
	    wordsList.add("li");
	    wordsList.add("ke");
	    wordsList.add("pi");
	    wordsList.add("zza");

		String inputString = "ilikepizza";
		findWordSegments(wordsList, inputString);
		System.out.println("Number of segments: "+count);
	}
}