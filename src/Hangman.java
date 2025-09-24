import  java.util.Random;
import java.util.Scanner;
import java.util.ArrayList;


public class Hangman {
    ArrayList<String>Guess = new ArrayList<>()
    int numbers;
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

    }
    public static void main(String[] args) {
        Hangman game = new Hangman();
        String word = game.getRandomWord();
        System.out.println("Your secret word is: " + word);

    }
}
