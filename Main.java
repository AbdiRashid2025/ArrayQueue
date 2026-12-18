

import java.util.Scanner;

public class Main {

    static Scanner input = new Scanner(System.in);
    static ArrayQueue queue = new ArrayQueue();

    static int jobCounter = 101;

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== PRINT JOB QUEUE MANAGEMENT =====");
            System.out.println("1. Add Print Job");
            System.out.println("2. Process Print Job");
            System.out.println("3. Display All Jobs");
            System.out.println("4. View First Job");
            System.out.println("5. Check Queue Size");
            System.out.println("6. Check if Queue is Empty");
            System.out.println("7. Check if Queue is Full");
            System.out.println("8. Expand Queue Capacity");
            System.out.println("9. Reset Queue");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    addJob();
                    break;

                case 2:
                    processJob();
                    break;

                case 3:
                    queue.displayAll();
                    break;

                case 4:
                    viewFirstJob();
                    break;

                case 5:
                    System.out.println("Queue Size: " + queue.size());
                    break;

                case 6:
                    if (queue.isEmpty()) {
                        System.out.println("Queue is Empty!");
                    } else {
                        System.out.println("Queue is Not Empty!");
                    }
                    break;

                case 7:
                    if (queue.isFull()) {
                        System.out.println("Queue is Full!");
                    } else {
                        System.out.println("Queue is Not Full!");
                    }
                    break;

                case 8:
                    queue.expandCapacity();
                    break;

                case 9:
                    queue.reset();
                    break;

                case 0:
                    System.out.println("Program Closed. Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice! Try Again.");
            }

        } while (choice != 0);

        input.close();
    }


    public static void addJob() {

        System.out.print("Enter Student Name: ");
        String studentName = input.nextLine();

        System.out.print("Enter Document Name: ");
        String documentName = input.nextLine();

        System.out.print("Enter Number of Pages: ");
        int pages = input.nextInt();
        input.nextLine();

        if (pages <= 0) {
            System.out.println("Pages must be greater than zero!");
            return;
        }

        String jobID = "J" + jobCounter;
        jobCounter++;

        Job newJob = new Job(
                studentName,
                pages,
                jobID,
                documentName
        );

        queue.enqueue(newJob);

        System.out.println("Print Job Added Successfully!");
        System.out.println("Your Job ID: " + jobID);
    }


    public static void processJob() {

        Job removedJob = queue.dequeue();

        if (removedJob != null) {
            System.out.println("\nProcessing Print Job:");
            removedJob.displayJob();
        }
    }


    public static void viewFirstJob() {

        Job firstJob = queue.first();

        if (firstJob != null) {
            System.out.println("\nFirst Job in Queue:");
            firstJob.displayJob();
        }
    }
}
