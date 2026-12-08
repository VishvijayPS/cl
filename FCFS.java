package FCFS;


import java.util.Scanner;

public class FCFS {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n;
        int bt[] = new int[10];
        int wt[] = new int[10];
        int tat[] = new int[10];

        System.out.print("Enter number of processes: ");
        n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter Burst Time for P" + (i + 1) + ": ");
            bt[i] = sc.nextInt();
        }

        wt[0] = 0;

        for (int i = 1; i < n; i++) {
            wt[i] = wt[i - 1] + bt[i - 1];
        }

        float avgWT = 0, avgTAT = 0;

        System.out.println("\nProcess\tBurst Time\tWaiting Time\tTurnaround Time");

        for (int i = 0; i < n; i++) {
            tat[i] = wt[i] + bt[i];

            avgWT += wt[i];
            avgTAT += tat[i];

            System.out.println("P" + (i + 1) + "\t" + bt[i] +
                    "\t\t" + wt[i] + "\t\t" + tat[i]);
        }

        System.out.println("\nAverage Waiting Time: " + (avgWT / n));
        System.out.println("Average Turnaround Time: " + (avgTAT / n));

        sc.close();
    }
}
