import java.io.File;
import  java.util.Random;
import java.util.Scanner;
import java.util.ArrayList;


public class Hangman {
    ArrayList<String> Guess = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    static char userName;
    int selection;
    int numbers;
    int wrongLetter = 0;

    String[] Words;

    public Hangman() {
        System.out.println("Welcome to Hangman");
        System.out.println("Choose a version to play: \n1 for food \n2 for shows \n3 for games");
        selection = scanner.nextInt();

        ArrayList<String> words = new ArrayList<>();

        try {
            File file = null;

            if (selection == 1) {
                file = new File("src/foods.txt");
            } else if (selection == 2) {
                file = new File("src/shows.txt");
            } else if (selection == 3) {
                file = new File("src/games.txt");
            }

            if (file != null) {
                Scanner fileScanner = new Scanner(file);
                while (fileScanner.hasNextLine()) {
                    words.add(fileScanner.nextLine().trim());
                }
                fileScanner.close();
            }
        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        Words = words.toArray(new String[0]);
        numbers = Words.length;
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

            System.out.println("Word so far: " + new String(maskedWord));


            System.out.println("Enter a letter:");
            userName = scanner.next().charAt(0);
            boolean correctLetter = false; // reset for each guess


            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) == userName) {
                    maskedWord[i] = userName;
                    correctLetter = true;
                }
            }


            if (!correctLetter) {
                wrongLetter++;
                System.out.println("incorrect");
                System.out.println("you have " + wrongLetter + " wrong letters at 6 you lose" );
            }
            if (!new String(maskedWord).contains("*")) {
                System.out.println("You missed the word " + wrongLetter + " times");
            }

        }


    }





    }
