/**
 * PalindromeDemo.java
 *
 * Your Name:        Buse Melek Yorulmaz
 * Your Student ID:  250444030
 * Your Date:        16.11.2026
 */

import java.util.Scanner;

public class PalindromeDemo {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        //Step 1: asking the user to enter a string
        System.out.print("Enter a string: ");
        String text = input.nextLine();

        //Step 2: creating a Stack and a Queue with capacity = text.length()
        int n = text.length();
        Stack stack = new Stack(n);
        Queue queue = new Queue(n);

        //Step 3: traversing the string from left to right and insert into both
        for (int i = 0; i < n; i++) {
            char ch = text.charAt(i);
            stack.push(ch);
            queue.enqueue(ch);
        }

        //Step 4: assuming the string is a palindrome
        boolean isPalindrome = true;

        //Step 5: comparing characters while the queue is not empty
        while (!queue.isEmpty() && !stack.isEmpty()) {
            char stackChar = stack.pop();
            char queueChar = queue.dequeue();

            if (stackChar != queueChar) {
                isPalindrome = false;
                break;
            }
        }

        //Step 6: displaying result
        if (isPalindrome) {
            System.out.println("\"" + text + "\" is a palindrome.");
        } else {
            System.out.println("\"" + text + "\" is not a palindrome.");
        }

        input.close();
    }
}
/*Expected Output:

Enter a string: HELLO
"HELLO" is not a palindrome.
---------------------------------
Enter a string: RADAR
"RADAR" is a palindrome.*/