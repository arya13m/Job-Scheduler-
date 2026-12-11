import java.util.ArrayList;
import java.time.LocalDateTime;
// import java.util.PriorityQueue;
public class Scheduler {
    private ArrayList<Job> allJobs;
    // private PriorityQueue<Job> queue;
    public Scheduler(){
        allJobs=new ArrayList<>();
        // queue=new PriorityQueue<>((job1,job2)->job1.getPriority()-job2.getPriority());

    }    public synchronized boolean isIdAvailable(int id) {

        for (int i = 0; i < allJobs.size(); i++) {

            if (allJobs.get(i).getId() == id) {
                return false;
            }
        }

        return true;
    }

    public synchronized void addJob(Job job) {

        if (!isIdAvailable(job.getId())) {
            System.out.println("Job ID already exists!");
            return;
        }

        allJobs.add(job);
        // queue.add(job);

        System.out.println("Job added successfully!");
    }
    public synchronized void viewAllJobs(){
        if(allJobs.size()==0){
            System.out.println("No Jobs available!");
            return;
        }
        for(int i=0;i<allJobs.size();i++){
            Job currentJob=allJobs.get(i);
            System.out.println("ID: "+ currentJob.getId()+"| Name: " + currentJob.getName() + " | Scheduled time: "+currentJob.getscheduledTime()+" | Priority: " + currentJob.getPriority() + " | Status: " + currentJob.getStatus() +" | Retry count: "+currentJob.getRetryCount()+"/"+currentJob.getMaxRetries());
        }
    }
    public synchronized void deleteJob(int id){
        boolean found=false;
        for(int i=0;i<allJobs.size();i++){
            Job currentJob=allJobs.get(i);
            if(currentJob.getId()==id){
                if(currentJob.getStatus().equals("Executing")){
                    System.out.println("Cannot delete a job that is executing.");
                    return;
                }
                allJobs.remove(i);
                // queue.remove(currentJob);
                found=true;
                System.out.println("Job deleted successfully!");
                break;
            }
        }
        if(!found){
            System.out.println("Job ID not found!");
        }

    }
    public void runNextJob(){
        Job nextJob=null;
        synchronized(this){
        LocalDateTime currentTime=LocalDateTime.now();
        for(int i=0;i<allJobs.size();i++){
            Job currentJob=allJobs.get(i);
            if(currentJob.getStatus().equals("Pending") && !currentJob.getscheduledTime().isAfter(currentTime)){
                if(nextJob==null || currentJob.getscheduledTime().isBefore(nextJob.getscheduledTime()) || ((currentJob.getPriority()<nextJob.getPriority())&&(currentJob.getscheduledTime().isEqual(nextJob.getscheduledTime())))){
                    nextJob=currentJob;
                }
            }
        }
        if(nextJob!=null){
            nextJob.setStatus("Executing");
            // queue.remove(nextJob);
        }}
        if(nextJob==null){
            System.out.println("No jobs ready to be executed yet!");
            return;
        }
        
        nextJob.execute();
        synchronized(this){
            if(nextJob.getStatus().equals("Failed")){
                if(nextJob.prepRetry()){
                    System.out.println("Retry Scheduled for : "+nextJob.getName());
                }
                else{
                    System.out.println("Maximum retries reached for : "+nextJob.getName());
                }
            }
        }
        
    }
    private synchronized boolean hasPendingJobs(){
        for(int i=0;i<allJobs.size();i++){
            if(allJobs.get(i).getStatus().equals("Pending")){
                return true;
            }
        }
        return false;
    }
    private synchronized boolean hasReadyJob(){
        LocalDateTime currentTime=LocalDateTime.now();
        for(int i=0;i<allJobs.size();i++){
            Job currentJob=allJobs.get(i);
            if(currentJob.getStatus().equals("Pending")&&!currentJob.getscheduledTime().isAfter(currentTime)){
                return true;
            }
        }
        return false;
    }
    public void automaticExecution(){
        if(!hasPendingJobs()){
            System.out.println("No pending jobs available!");
            return;
        }
        
        System.out.println("Automatic execution started...");
        while(hasPendingJobs()){
            if(hasReadyJob()){
            runNextJob();}
            else{

            
            try{
                Thread.sleep(1000);
            }
            catch(InterruptedException e){
                System.out.println("Scheduler interrupted!");
                Thread.currentThread().interrupt();
                return;

            }
        }
    }
    System.out.println("Automatic execution completed. Check Job status for results");
}}
