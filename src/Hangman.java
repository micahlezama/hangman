import  java.util.Random;

public class Hangman {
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
    public static void main(String[] args) {


    }
}
