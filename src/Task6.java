public class Task6 {
    public static void main(String[] args) {
        String star = "* ";
        int ROW = 0;
        int COL = 4;

        for(int row = 4; row >= ROW; row--)
        {
            // Inner loop goes across the row through the columns
            for(int col = 0; col <= COL; col++)
            {
                System.out.printf(star);
            }
            COL = COL - 1;

            System.out.println("");
        }
    }
}
