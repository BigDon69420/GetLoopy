public class task5 {
    public static void main(String[] args) {
        String star = "* ";
        int ROW = 4;
        int COL = 0;

        for(int row = 0; row <= ROW; row++)
        {
            // Inner loop goes across the row through the columns
            for(int col = 0; col <= COL; col++)
            {
                System.out.printf(star);
            }
            COL = COL + 1;

            System.out.println("");
        }
    }
}

