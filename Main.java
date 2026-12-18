
public class Main {

    static ArrayQueue queue = new ArrayQueue();

    public static void main(String[] args) {

        System.out.println("===== PRINT JOB QUEUE MANAGEMENT =====");


        System.out.println("\nTEST 1: Dequeue from Empty Queue");
        processJob();


        System.out.println("\nTEST 2: Add Four Jobs");

        addJob("Ahmed", "Assignment.pdf", 5, "J101");
        addJob("Abdi", "Report.docx", 3, "J102");
        addJob("Hassan", "Research.pdf", 7, "J103");
        addJob("Mohamed", "Project.docx", 4, "J104");

        queue.displayAll();


        System.out.println("\nTEST 3: Dequeue Two Jobs");

        processJob();
        processJob();


        System.out.println("\nTEST 4: Add Two More Jobs");

        addJob("Ali", "Database.pdf", 6, "J105");
        addJob("Omar", "Network.pdf", 8, "J106");

        queue.displayAll();

        System.out.println("\nTEST 5: Add One More Job");

        addJob("Abdullahi", "JavaProject.pdf", 10, "J107");

        System.out.println("\nQueue after expansion:");
        queue.displayAll();

        System.out.println("Queue Size: " + queue.size());


        System.out.println("\nTEST 6: Display and Dequeue All Jobs");

        System.out.println("All Jobs:");
        queue.displayAll();

        System.out.println("\nProcessing All Jobs:");

        while (!queue.isEmpty()) {
            processJob();
        }

        System.out.println("Queue is Empty: " + queue.isEmpty());


        System.out.println("\nTEST 7: Expand Capacity Separately");

        addJob("Ahmed", "Test1.pdf", 2, "J108");
        addJob("Abdi", "Test2.pdf", 3, "J109");

        int oldSize = queue.size();

        System.out.println("\nBefore Expansion:");
        queue.displayAll();

        queue.expandCapacity();

        System.out.println("\nAfter Expansion:");
        queue.displayAll();

        System.out.println("Old Size: " + oldSize);
        System.out.println("New Size: " + queue.size());

        System.out.println("\n===== PROGRAM COMPLETED =====");
    }


    public static void addJob(
            String studentName,
            String documentName,
            int pages,
            String jobID) {

        Job newJob = new Job(
                studentName,
                pages,
                jobID,
                documentName
        );

        queue.enqueue(newJob);

        System.out.println("Job Added: " + jobID);
    }


    public static void processJob() {

        Job removedJob = queue.dequeue();

        if (removedJob != null) {
            System.out.println("\nProcessing Print Job:");
            removedJob.displayJob();
        }
    }
}
