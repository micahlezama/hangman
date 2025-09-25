import  java.util.Random;
import java.util.Scanner;
import java.util.ArrayList;


public class Hangman {
    ArrayList<String>Guess = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    static char userName;
    int numbers;
    int wrongLetter = 0;

    String[] Words = {"one", "two"};


    public Hangman(){
        numbers = 2;
        System.out.println("Welcome to Hangman");
    }

    public String getRandomWord(){
        Random rand = new Random();
        String secretWord = Words[rand.nextInt(numbers)];
        return secretWord;
    }

    public String guessLetter(){
        while( wrongLetter > 5 ){
            System.out.println("Wrong letter try again");
        }
        return null;

    }
    public static void main(String[] args) {
        Hangman game = new Hangman();
        String word = game.getRandomWord();
        int length = word.length();
        char[] maskedWord = new char[length];
        int wrongLetter = 0;
        for (int i = 0; i< length; i++){
            maskedWord[i] = '*';
        }

        while (wrongLetter < 6 && new String(maskedWord).contains("*")) {
            // show masked word
            System.out.println("Word so far: " + new String(maskedWord));

            // ask for a letter
            System.out.println("Enter a letter:");
            userName = scanner.next().charAt(0);
            boolean correctLetter = false; // reset for each guess

            // loop through the word
            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) == userName) {
                    maskedWord[i] = userName;  // reveal correct letter
                    correctLetter = true;
                }
            }

            // after checking the whole word
            if (!correctLetter) {
                wrongLetter++;
                System.out.println("Letter not in the word");
            }
        }


    }





    }
