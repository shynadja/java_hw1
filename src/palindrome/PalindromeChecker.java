import java.util.Scanner;

public class PalindromeChecker {
    
    public static boolean isPalindrome(int number) {
        if (number < 0) return false;
        
        int original = number;
        int reversed = 0;
        
        while (number > 0) {
            reversed = reversed * 10 + number % 10;
            number /= 10;
        }
        
        return original == reversed;
    }
    
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Проверка числа на палиндром");
            System.out.print("Введите число: ");
            
            int number = scanner.nextInt();
            boolean result = isPalindrome(number);
            
            System.out.println("Число " + number + " - " + 
                              (result ? "является палиндромом" : "не является палиндромом"));
        }
    }
}