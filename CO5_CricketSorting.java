import java.util.*;

class Delivery {
    int over, ball;

    Delivery(int over, int ball) {
        this.over = over;
        this.ball = ball;
    }
}

public class CO5_CricketSorting {

    static void countingSortBall(Delivery[] arr) {
        int n = arr.length;
        Delivery[] output = new Delivery[n];
        int[] count = new int[13];

        for (Delivery d : arr)
            count[d.ball]++;

        for (int i = 1; i < count.length; i++)
            count[i] += count[i - 1];

        for (int i = n - 1; i >= 0; i--) {
            output[count[arr[i].ball] - 1] = arr[i];
            count[arr[i].ball]--;
        }

        System.arraycopy(output, 0, arr, 0, n);
    }

    static void countingSortOver(Delivery[] arr) {
        int n = arr.length;
        Delivery[] output = new Delivery[n];
        int[] count = new int[51];

        for (Delivery d : arr)
            count[d.over]++;

        for (int i = 1; i < count.length; i++)
            count[i] += count[i - 1];

        for (int i = n - 1; i >= 0; i--) {
            output[count[arr[i].over] - 1] = arr[i];
            count[arr[i].over]--;
        }

        System.arraycopy(output, 0, arr, 0, n);
    }

    static void radixSort(Delivery[] arr) {
        countingSortBall(arr);
        countingSortOver(arr);
    }

    public static void main(String[] args) {

        Delivery[] arr = {
            new Delivery(2,4),
            new Delivery(1,1),
            new Delivery(3,6),
            new Delivery(1,5),
            new Delivery(2,2),
            new Delivery(3,1),
            new Delivery(1,3),
            new Delivery(2,6),
            new Delivery(3,4),
            new Delivery(1,2)
        };

        radixSort(arr);

        System.out.println("Sorted Deliveries:");

        for (Delivery d : arr)
            System.out.print("(" + d.over + "," + d.ball + ") ");
    }
}