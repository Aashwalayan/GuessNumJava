import java.util.Scanner;
import java.util.Random;

public class GuessNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int choice = 0;
        boolean running = true;
        do {
            System.out.println("-----Pick Game Mode-----");
            System.out.println("1: You Guess The Number");
            System.out.println("2: Computer Guesses The Number");
            System.out.println("3: Quit");

            choice = sc.nextInt();

            if(choice == 3 || choice == 1 || choice == 2){
                if(choice == 3) {
                    System.out.println("Quiting...");
                }
                break;
            }else{
                System.out.println("Invalid Choice!");
            }
        }while(true);

        switch(choice){
            case 1:
                Random rand = new Random();
                int num = rand.nextInt(100) + 1;
                int attempts = 0;
                do{
                    System.out.println("Guess The Number! (1 - 100): ");
                    int guess = sc.nextInt();
                    attempts++;
                    if(guess < 1 || guess > 100){
                        System.out.println("Guess Out Of Range!");
                    }else if(guess == num){
                        System.out.println("You Guessed The Number!");
                        if(attempts == 1){
                            System.out.println("You Took 1 attempt!");
                        }else{
                            System.out.println("You Took " + attempts + " attempts!");
                        }
                        break;
                    } else if (guess > num) {
                        System.out.println("Guess Lower!");
                    }else if (guess < num){
                        System.out.println("Guess Higher!");
                    }else{
                        System.out.println("Invalid Guess!");
                    }
                }while(true);
                break;
            case 2:
                System.out.println("Choose Computer Intelligence");
                System.out.println("1: High");
                System.out.println("2: Low");
                int intelligence = sc.nextInt();

                switch(intelligence){
                    case 1:
                        int secretNum;
                        int compAttempts = 0;
                        int compGuess;
                        System.out.println("Enter The Secret Number(1 - 100): ");
                        secretNum = sc.nextInt();
                        if(secretNum > 100 || secretNum < 1) {
                            System.out.println("Out Of Range!");
                        } else{
                            Random r = new Random();
                            compGuess = r.nextInt(100) + 1;
                            int left = 0, right = 100;
                            do{
                                System.out.println("Is Your Number " + compGuess + "?");
                                System.out.println("1: Yes");
                                System.out.println("2: Guess Higher");
                                System.out.println("3: Guess Lower");
                                int answer = sc.nextInt();

                                if(answer == 1){
                                    System.out.println("Your Number Was " + compGuess +"!");
                                    compAttempts++;
                                    System.out.println("I Took " + compAttempts + " attempts!");
                                    break;
                                } else if (answer == 2) {
                                    left = compGuess + 1;
                                    compGuess = left + (right - left) / 2;
                                    compAttempts++;
                                }else if (answer == 3){
                                    right = compGuess - 1;
                                    compGuess = left + (right - left) / 2;
                                    compAttempts++;
                                }else{
                                    System.out.println("Invalid Entry!");
                                }
                            }while(true);
                        }
                        break;

                    case 2:
                        int secretNum1;
                        int compAttempts1 = 0;
                        int compGuess1;
                        System.out.println("Enter The Secret Number(1 - 100): ");
                        secretNum1 = sc.nextInt();
                        if(secretNum1 > 100 || secretNum1 < 1) {
                            System.out.println("Out Of Range!");
                        } else{
                            Random r = new Random();
                            compGuess1 = r.nextInt(100) + 1;
                            int left = 0, right = 100;
                            do{
                                System.out.println("Is Your Number " + compGuess1 + "?");
                                System.out.println("1: Yes");
                                System.out.println("2: Guess Higher");
                                System.out.println("3: Guess Lower");
                                int answer = sc.nextInt();

                                if(answer == 1){
                                    System.out.println("Your Number Was " + compGuess1 +"!");
                                    compAttempts1++;
                                    System.out.println("I Took " + compAttempts1 + " attempts!");
                                    break;
                                } else if (answer == 2) {
                                    left = compGuess1 + 1;
                                    compGuess1 = r.nextInt(right - left + 1) + left;
                                    compAttempts1++;
                                }else if (answer == 3){
                                    right = compGuess1 - 1;
                                    compGuess1 = r.nextInt(right - left + 1) + left;
                                    compAttempts1++;
                                }else{
                                    System.out.println("Invalid Entry!");
                                }
                            }while(true);
                        }
                        break;
                }

                break;
        }
    }
}
