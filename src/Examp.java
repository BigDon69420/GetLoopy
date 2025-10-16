import java.util.Random;

public class Examp {
        public static void main(String[] args)
        {
            Random rnd = new Random();

            int die1, die2, dieRoll;

            // a for loop to generate a series of die rolls
            System.out.println("Die1 Die2  DieRoll");
            for(int x =0; x <= 20;x++)
            {
                die1 = rnd.nextInt(6) + 1; // 0-5 + 1 is 1-6
                die2 = rnd.nextInt(6) + 1;
                dieRoll = die1 + die2;

                System.out.printf("%3d %3d %5d\n",die1, die2, dieRoll);
            }

        }
    }

