public class Task7 {
    public static void main(String[] args) {
        final int ROW = 5;
        final int COL = 5;
        String star = "* ";

        for(int row = 1; row <= ROW; row++)
        {
            // Inner loop goes across the row through the columns
            for(int col = 1; col <= COL; col++)
            {
                System.out.printf(star);
            }
            System.out.println("");
        }
    }
}
