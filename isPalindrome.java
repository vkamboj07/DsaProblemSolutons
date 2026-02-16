class Solution {
    
    public boolean isPalindrome(int inputNumber) {
        
        // Negative numbers are not palindrome
        if(inputNumber < 0) {
            return false;
        }
        
        int originalNumber = inputNumber;
        int reversedNumber = 0;
        
        while(originalNumber > 0) {
            
            int lastDigit = originalNumber % 10;
            reversedNumber = reversedNumber * 10 + lastDigit;
            originalNumber = originalNumber / 10;
        }
        
        return inputNumber == reversedNumber;
    }
}
