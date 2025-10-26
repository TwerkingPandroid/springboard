package GreedyApproach.Assignment1;

class Tester {
    
    public static int findSwapCount(String inputString)  { 
        int openBrackets = 0;
        int swaps = 0;

        // Traverse the string to find the number of swaps needed
        for (char ch : inputString.toCharArray()) {
            if (ch == '(') {
                openBrackets++;
            } else {
                openBrackets--;
            }

            // If openBrackets is negative, it means we have an excess ')'
            // which needs to be swapped with a '(' from the right.
            if (openBrackets < 0) {
                // Increment swap count for this imbalance
                swaps++;
                // Reset the balance as if a swap has occurred, fixing the prefix
                openBrackets = 0;
            }
        }
        return swaps;
    } 
  
    public static void main(String args[])  { 
        String inputString = "())()("; 
        System.out.println("Number of swaps: "+findSwapCount(inputString)); 
        
        String inputString2 = "))((";
        System.out.println("Number of swaps for " + inputString2 + ": " + findSwapCount(inputString2));
    } 

}