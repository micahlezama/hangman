import  java.util.Random;
import java.util.Scanner;
import java.util.ArrayList;


public class Hangman {
    ArrayList<String>Guess = new ArrayList<>();
    Scanner scanner = new Scanner(System.in);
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
        for (int i = 0; i< length; i++){
            maskedWord[i] = '*';
        }
        System.out.println("Your secret word is: " + new String(maskedWord));



    }
}
