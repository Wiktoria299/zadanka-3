import java.util.*;


    public class Main {
        public static void main(String[] args) {
            Random rand = new Random();
            Scanner scanner = new Scanner(System.in);

            // Zad 1
            int[] tab1 = new int[10];
            for (int i = 0; i < tab1.length; i++) tab1[i] = rand.nextInt(21) - 10;
            System.out.println("Zadanie 1:");
            for (int n : tab1) System.out.print(n + " ");
            System.out.println();
            int min = tab1[0], max = tab1[0], sum = 0;
            for (int n : tab1) {
                if (n < min) min = n;
                if (n > max) max = n;
                sum += n;
            }
            double avg = (double) sum / tab1.length;
            int less = 0, more = 0;
            for (int n : tab1) {
                if (n < avg) less++;
                else if (n > avg) more++;
            }
            System.out.println("Min: " + min + ", max: " + max);
            System.out.printf("Średnia: %.2f\n", avg);
            System.out.println("Mniejszych od śr.: " + less);
            System.out.println("Większych od śr.: " + more);
            System.out.println("Liczby w odwrotnej kolejności:");
            for (int i = tab1.length - 1; i >= 0; i--) System.out.print(tab1[i] + " ");
            System.out.println();

            // Zad 2
            int[] tab2 = new int[20];
            for (int i = 0; i < 20; i++) tab2[i] = rand.nextInt(10) + 1;
            System.out.println("\nZadanie 2:");
            for (int n : tab2) System.out.print(n + " ");
            System.out.println();
            int[] count = new int[11];
            for (int n : tab2) count[n]++;
            for (int i = 1; i <= 10; i++) System.out.println(i + " - " + count[i]);

            // Zad 3
            int[][] matrix = new int[5][5];
            int[] colMin = new int[5];
            int[] colMax = new int[5];
            System.out.println("\nZadanie 3:");
            for (int i = 0; i < 5; i++) {
                colMin[i] = 6;
                colMax[i] = -6;
            }
            for (int i = 0; i < 5; i++) {
                for (int j = 0; j < 5; j++) {
                    matrix[i][j] = rand.nextInt(11) - 5;
                    if (matrix[i][j] < colMin[j]) colMin[j] = matrix[i][j];
                    if (matrix[i][j] > colMax[j]) colMax[j] = matrix[i][j];
                    System.out.print(matrix[i][j] + "\t");
                }
                System.out.println();
            }
            System.out.println("Minima kolumn:");
            for (int i : colMin) System.out.print(i + "\t");
            System.out.println("\nMaksima kolumn:");
            for (int i : colMax) System.out.print(i + "\t");
            System.out.println();

            // Zad 4
            System.out.println("\nZadanie 4:");
            int number = scanner.nextInt();
            int[] binZM = new int[32];
            int abs = Math.abs(number);
            for (int i = 31; i >= 0; i--) {
                binZM[i] = abs % 2;
                abs /= 2;
            }
            System.out.print("Liczba " + number + " binarnie: ");
            if (number < 0) System.out.print("1.");
            else System.out.print("0.");
            boolean start = false;
            for (int i = 0; i < 32; i++) {
                if (!start && binZM[i] == 1) start = true;
                if (start) System.out.print(binZM[i]);
            }
            System.out.println();

            // Zad 5
            System.out.println("\nZadanie 5:");
            int[] zu1 = new int[32];
            int[] zu2 = new int[32];
            for (int i = 0; i < 32; i++) zu1[i] = binZM[i];
            if (number < 0) {
                for (int i = 0; i < 32; i++) zu1[i] = binZM[i] == 0 ? 1 : 0;
                for (int i = 31; i >= 0; i--) {
                    if (zu1[i] == 0) {
                        zu2[i] = 1;
                        for (int j = i - 1; j >= 0; j--) zu2[j] = zu1[j];
                        break;
                    } else zu2[i] = 0;
                }
            } else {
                for (int i = 0; i < 32; i++) zu2[i] = binZM[i];
            }
            System.out.print("ZU1: ");
            for (int i = 0; i < 32; i++) System.out.print(zu1[i]);
            System.out.println();
            System.out.print("ZU2: ");
            for (int i = 0; i < 32; i++) System.out.print(zu2[i]);
            System.out.println();

            // Zad 9
            System.out.println("\nZadanie 9:");
            int n = scanner.nextInt();
            boolean[][] tabBool = new boolean[n][n];
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    tabBool[i][j] = gcd(i + 1, j + 1) == 1;
                }
            }
            for (int i = 0; i <= n; i++) {
                if (i == 0) System.out.print("  ");
                else System.out.print(i + " ");
            }
            System.out.println();
            for (int i = 0; i < n; i++) {
                System.out.print((i + 1) + " ");
                for (int j = 0; j < n; j++) {
                    System.out.print(tabBool[i][j] ? "+ " : ". ");
                }
                System.out.println();
            }
        }

        static int gcd(int a, int b) {
            while (b != 0) {
                int t = b;
                b = a % b;
                a = t;
            }
            return a;
        }
    }

