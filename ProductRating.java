public class ProductRating {
    public static void main(String[] args) {
        // rows = customers, columns = {Product, Package, Delivery}
        int[][] ratings = {
            {4, 5, 4}, // Customer 1
            {3, 5, 3}, // Customer 2
            {4, 5, 3}, // Customer 3
            {1, 2, 1}  // Customer 4
        };

        int customers = ratings.length;
        int criteria = ratings[0].length;

        System.out.println("Rating Product Package Delivery");

        // compute average per criterion (column)
        double[] colAvg = new double[criteria];
        for (int j = 0; j < criteria; j++) {
            int sum = 0;
            for (int i = 0; i < customers; i++) sum += ratings[i][j];
            colAvg[j] = (double) sum / customers;
        }

        // print criterion averages with 2 decimal places
        System.out.print("Average ");
        for (int j = 0; j < criteria; j++) {
            System.out.printf("%.2f", colAvg[j]);
            if (j < criteria - 1) System.out.print(" ");
        }
        System.out.println();

        // compute and print each customer's average
        for (int i = 0; i < customers; i++) {
            int sum = 0;
            for (int j = 0; j < criteria; j++) sum += ratings[i][j];
            double avg = (double) sum / criteria;
            System.out.printf("Customer %d provide the average rating %.2f%n", i + 1, avg);
        }
    }
}
