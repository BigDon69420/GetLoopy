import java.util.Random;
import java.util.Scanner;
public class DieRoller {
    public static void main(String[] args) {
        final int ROW = 0;
        final int COL = 0;
        int roll = 0;
        int sum = 0;
        int random1 = 0;
        int random2 = 0;
        int random3 = 0;
        boolean done = false;
        boolean randDone = false;
        String yesOrNo = "";
        System.out.println("Welcome to the dice roller, the game will play until you roll the same numner on all 3 dice!");
        System.out.println("Would you like to play?(Y/N)");
        Scanner input = new Scanner(System.in);
        yesOrNo = input.nextLine();
        do {
            if (yesOrNo.equals("Y")) {
                System.out.println("Roll  Die1  Die2  Die3  Sum");
                System.out.println("---------------------------");
                do {
                    roll = roll + 1;
                    Random rand = new Random();
                    random1 = rand.nextInt(6) + 1;
                    random2 = rand.nextInt(6) + 1;
                    random3 = rand.nextInt(6) + 1;
                    sum = random1 + random2 + random3;
                    for (int row = 0; row <= ROW; row++) {
                        // Inner loop goes across the row through the columns
                        for (int col = 0; col <= COL; col++) {
                            System.out.printf("%2d %5d %5d %5d %5d\n",roll , random1 ,  random2 , random3 , sum );
                        }
                    }
                    if(random1 == random2 && random2 == random3){
                            randDone = true;

                    }
                }while(!randDone);
                System.out.println("Would you like to play again?(Y/N)");
                Scanner input2 = new Scanner(System.in);
                yesOrNo = input2.nextLine();
                randDone = false;
                roll = 0;
                if(yesOrNo.equals("N")) {
                    done = true;
                }else done = false;
            } else if (yesOrNo.equals("N")) {
                done = true;
            }


        }while (!done);
    }
}
