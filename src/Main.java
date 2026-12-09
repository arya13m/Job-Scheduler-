import java.util.ArrayList;
import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        ArrayList<Job> jobs=new ArrayList<>();
        
        Scanner sc=new Scanner(System.in);
        Job job1=new Job(101,"Welcome Email",1);
        Job job2=new Job(102,"Monthly Report",2);
        Job job3=new Job(103,"Backup Database",3);
        jobs.add(job1);
        jobs.add(job2);
        jobs.add(job3);
        int choice=0;
        while(choice!=5){
            System.out.println("================JOB SCHEDULER=================");
            System.out.println("1. View All Jobs");
            System.out.println("2. Execute a Job");
            System.out.println("3. Add a new Job");
            System.out.println("4. Delete a Job");
            System.out.println("5. Exit");
            System.out.println("Enter your choice: ");
            if(sc.hasNextInt()){
                choice=sc.nextInt();
            }
            else{
                System.out.println("Enter a valid number!");
                sc.next();
                continue;
            }
            switch(choice){
                case 1:
                    if(jobs.size()==0){
                        System.out.println("No Jobs available!");
                    }
                    else{
                        for(int i=0;i<jobs.size();i++){
                        Job job=jobs.get(i);
                        System.out.println("ID: "+job.getId()+" | Name: "+job.getName()+ "| Priority: "+job.getPriority()+ "| S1tatus: "+job.getStatus());
                    }}
                    break;
                case 2:
                    System.out.println("Enter Job ID: ");
                    if(!sc.hasNextInt()){
                        System.out.println("Invalid Job ID!");
                        sc.next();
                        break;

                    }
                    int searchId=sc.nextInt();
                    boolean found=false;
                    for(int i=0;i<jobs.size();i++){
                        Job job=jobs.get(i);
                        if(job.getId()==searchId){
                            job.execute();
                            found=true;
                            break;
                        }
                    }
                    if(found==false){
                        System.out.println("Job ID not found!");
                    }
                    break;
                case 3:
                    System.out.println("Enter Job ID: ");
                    if(!sc.hasNextInt()){
                        System.out.println("Invalid Job ID!");
                        sc.next();
                        break;
                    }
                    int newId=sc.nextInt();
                    if(newId<=0){
                        System.out.println("Job ID cannot be a negative number! Try again");
                        break;
                    }
                    sc.nextLine();
                    boolean exists=false;
                    for(int i=0;i<jobs.size();i++){
                        Job job=jobs.get(i);
                        if(job.getId()==newId){
                            
                            exists=true;
                            break;
                        }
                    }
                    if(exists){
                        System.out.println("ID already exists! Try a different ID.");
                        
                    }
                    else{
                        
                    
                    System.out.println("Enter Job Name: ");
                    String newName=sc.nextLine().trim();
                    if(newName.isEmpty()){
                        System.out.println("Job Name cannot be empty!");
                        break;
                    }
                    System.out.println("Enter priority : ");
                    if(!sc.hasNextInt()){
                        System.out.println("Priority must be a number!");
                        break;
                    }
                    int newPriority=sc.nextInt();
                    if(newPriority<=0){
                        System.out.println("Priority must be a positive number!");
                        break;
                    }
                    
                    Job newJob=new Job(newId, newName, newPriority);
                    jobs.add(newJob);
                    System.out.println("New Job added Successfully!");}
                    break;
                case 4:
                    System.out.println("Enter a Job ID to delete: ");
                    if(!sc.hasNextInt()){
                        System.out.println("Enter a valid Job ID!");
                        sc.next();
                        break;
                    }
                    int deleteId=sc.nextInt();
                    if(deleteId<=0){
                        System.out.println("Job ID must be positive!");
                        break;
                    }
                    boolean deleted=false;
                    for(int i=0;i<jobs.size();i++){
                        Job job=jobs.get(i);
                        if(job.getId()==deleteId){
                            jobs.remove(i);
                            deleted=true;
                            System.out.println("Job deleted Successfully!");
                            break;
                        }
                        
                    }
                    if(deleted==false){
                        System.out.println("Job ID not found!");
                        
                    }
                    break;

                case 5:
                    System.out.println("Exiting Job Scheduler...");
                    break;
                default:
                    System.out.println("Invalid choice. Try again!");
            }

        }
sc.close();

    }
}