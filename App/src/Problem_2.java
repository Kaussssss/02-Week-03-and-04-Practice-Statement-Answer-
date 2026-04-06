import java.util.*;

class Client {
    String name;
    int riskScore;
    double balance;

    public Client(String name, int riskScore, double balance) {
        this.name = name;
        this.riskScore = riskScore;
        this.balance = balance;
    }

    public String toString() {
        return name + "(" + riskScore + ")";
    }
}

public class Problem_2 {

    public static void bubbleSort(Client[] arr) {
        int n = arr.length;
        int swaps = 0;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].riskScore > arr[j + 1].riskScore) {
                    Client temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swaps++;
                }
            }
        }
        System.out.println("Bubble Swaps: " + swaps);
    }

    public static void insertionSort(Client[] arr) {
        for (int i = 1; i < arr.length; i++) {
            Client key = arr[i];
            int j = i - 1;

            while (j >= 0 && compare(arr[j], key) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    private static int compare(Client a, Client b) {
        if (a.riskScore != b.riskScore)
            return b.riskScore - a.riskScore; // DESC
        return Double.compare(a.balance, b.balance);
    }

    public static void topClients(Client[] arr) {
        System.out.println("Top Risk Clients:");
        for (int i = 0; i < Math.min(10, arr.length); i++) {
            System.out.println(arr[i]);
        }
    }

    public static void main(String[] args) {
        Client[] arr = {
                new Client("C", 80, 2000),
                new Client("A", 20, 5000),
                new Client("B", 50, 3000)
        };

        bubbleSort(arr);
        System.out.println(Arrays.toString(arr));

        insertionSort(arr);
        System.out.println(Arrays.toString(arr));

        topClients(arr);
    }
}