import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập số hàng của mảng: ");
        int row = scanner.nextInt();
        System.out.print("Nhập số cột của mảng: ");
        int col = scanner.nextInt();

        int[][] arr = new int[row][col];
        int sumEven = 0;
        int sumOdd = 0;

        System.out.println("Nhập các phần tử của mảng:");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print("Phần tử [" + i + "][" + j + "]: ");
                arr[i][j] = scanner.nextInt();

                if (arr[i][j] % 2 == 0) {
                    sumEven += arr[i][j];
                } else {
                    sumOdd += arr[i][j];
                }
            }
        }
        System.out.println("Tổng các số chẵn: " + sumEven);
        System.out.println("Tổng các số lẻ: " + sumOdd);
    }
}