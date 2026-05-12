
import java.util.Scanner;

public class ChatBot {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== AI CHATBOT =====");
        System.out.println("Type 'bye' to exit.\n");

        while (true) {

            System.out.print("You: ");
            String userInput = sc.nextLine().toLowerCase();

            if (userInput.equals("bye")) {
                System.out.println("Bot: Goodbye! Have a nice day.");
                break;
            } // Rule-based responses
            else if (userInput.contains("hello") || userInput.contains("hi")) {
                System.out.println("Bot: Hello! How can I help you?");
            } else if (userInput.contains("how are you")) {
                System.out.println("Bot: I am fine. Thank you!");
            } else if (userInput.contains("your name")) {
                System.out.println("Bot: I am a Java AI Chatbot.");
            } else if (userInput.contains("course")) {
                System.out.println("Bot: This internship focuses on Java development.");
            } else if (userInput.contains("java")) {
                System.out.println("Bot: Java is a powerful object-oriented programming language.");
            } else if (userInput.contains("time")) {
                System.out.println("Bot: Sorry, I cannot access real-time clock.");
            } else {
                System.out.println("Bot: Sorry, I don't understand that.");
            }
        }

        sc.close();
    }
}
