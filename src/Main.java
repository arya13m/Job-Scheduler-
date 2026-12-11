import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Scheduler scheduler = new Scheduler();
        scheduler.addJob(new Job(101, "Welcome Email", 1,LocalDateTime.now().plusMinutes(3)));
        scheduler.addJob(new Job(102, "Monthly Report", 2,LocalDateTime.now().plusMinutes(2)));
        scheduler.addJob(new Job(103, "Backup Database", 3,LocalDateTime.now().minusMinutes(1)));

        int choice = 0;
        Thread schedulerThread=null;

        while (choice != 6) {

            System.out.println("================JOB SCHEDULER=================");
            System.out.println("1. View All Jobs");
            System.out.println("2. Execute a Job");
            System.out.println("3. Add a new Job");
            System.out.println("4. Delete a Job");
            System.out.println("5. Automatic Execution");
            System.out.println("6. Exit");
            System.out.println("Enter your choice:");

            if (sc.hasNextInt()) {
                choice = sc.nextInt();
            } else {
                System.out.println("Enter a valid number!");
                sc.next();
                continue;
            }
            switch (choice) {

                case 1:
                    scheduler.viewAllJobs();
                    break;

                case 2:
                    if(schedulerThread!=null && schedulerThread.isAlive()){
                        System.out.println("Automatic execution is already running!");
                    }
                    else{
                    scheduler.runNextJob();}
                    break;

                case 3:

                    System.out.println("Enter Job ID:");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid Job ID!");
                        sc.next();
                        break;
                    }

                    int newId = sc.nextInt();

                    if (newId <= 0) {
                        System.out.println("Job ID must be positive!");
                        break;
                    }
                    if (!scheduler.isIdAvailable(newId)) {
                        System.out.println("Job ID already exists!");
                        break;
                    }

                    sc.nextLine();

                    System.out.println("Enter Job Name:");
                    String newName = sc.nextLine().trim();

                    if (newName.isEmpty()) {
                        System.out.println("Job Name cannot be empty!");
                        break;
                    }

                    System.out.println("Enter Priority:");

                    if (!sc.hasNextInt()) {
                        System.out.println("Priority must be a number!");
                        sc.next();
                        break;
                    }

                    int newPriority = sc.nextInt();

                    if (newPriority <= 0) {
                        System.out.println("Priority must be positive!");
                        break;
                    }
                    sc.nextLine();
                    System.out.println("Enter a scheduled date and time for execution (yyyy-MM-dd HH:mm): ");
                    String DateTimeInput=sc.nextLine();
                    LocalDateTime scheduledTime;
                    try{
                        DateTimeFormatter formatter=DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
                        scheduledTime=LocalDateTime.parse(DateTimeInput,formatter);
                        if(scheduledTime.isBefore(LocalDateTime.now())){
                            System.out.println("Scheduled Time cannot be in the past");
                            break;
                        }
                    }
                    catch(DateTimeParseException e){
                        System.out.println("Invalid Date/Time format!");
                        break;

                    }

                    Job newJob = new Job(newId, newName, newPriority,scheduledTime);

                    scheduler.addJob(newJob);
                    break;

                case 4:

                    System.out.println("Enter a Job ID to delete:");

                    if (!sc.hasNextInt()) {
                        System.out.println("Enter a valid Job ID!");
                        sc.next();
                        break;
                    }

                    int deleteId = sc.nextInt();

                    if (deleteId <= 0) {
                        System.out.println("Job ID must be positive!");
                        break;
                    }

                    scheduler.deleteJob(deleteId);
                    break;

                case 5:
                    if(schedulerThread!=null && schedulerThread.isAlive()){
                        System.out.println("Scheduler is already running");
                    }
                    else{
                        schedulerThread=new Thread(()->{
                            scheduler.automaticExecution();
                        });
                        schedulerThread.start();
                        
                    }
                   
                    break;

                case 6:
                    System.out.println("Exiting Job Scheduler...");
                    if(schedulerThread!=null && schedulerThread.isAlive()){
                        schedulerThread.interrupt();
                        try{
                        schedulerThread.join();

                             }
                        catch(InterruptedException e){
                             Thread.currentThread().interrupt();
                             }}

                    
                    break;

                default:
                    System.out.println("Invalid choice. Try again!");
            
        }}
        
        sc.close();
    }}

