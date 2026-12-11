import java.time.LocalDateTime;
public class Job {
    private int id;
    private LocalDateTime scheduledTime;
    private String name;
    private int priority;
    private String status;
    private long sequenceNumber;
    private int retryCount;
    private int maxRetries;
    private int attemptCount;
    public Job(int id, String name, int priority,LocalDateTime scheduledTime){
        this.name=name;
        this.status="Pending";
        this.id=id;
        this.priority=priority;
        this.scheduledTime=scheduledTime;
        this.retryCount=0;
        this.attemptCount=0;
        this.maxRetries=3;
    }
    public int getId(){
        return id;
    }
    public int getRetryCount(){
        return retryCount;
    }
    public int getMaxRetries(){
        return maxRetries;
    }

    public int getPriority(){
        return priority;
    }
    public String getName(){
        return name;
    }
    public String getStatus(){
        return status;
    }
    public void setStatus(String status){
        this.status=status;
    }
    public long getsequenceNumber(){
        return sequenceNumber;
    }
    public LocalDateTime getscheduledTime(){
        return scheduledTime;
    }
    public void setscheduledTime(LocalDateTime scheduledTime){
        this.scheduledTime=scheduledTime;

    }
    public boolean prepRetry(){
        if(retryCount<maxRetries){
            retryCount++;
            status="Pending";
            return true;
        }
        return false;
    }
    public void execute(){
        if(status.equals("Completed")){
            System.out.println("The job has already been completed!");
            return;
        }
        status="Executing";
        System.out.println("Executing "+name);
        try{
            Thread.sleep(5000);
        }
        catch(InterruptedException e){
            System.out.println("Job execution interrupted.");
            status="Interrupted";
            Thread.currentThread().interrupt();
            return;
        }
        
        attemptCount++;
        if(attemptCount==1){
            status="Failed";
            System.out.println("Job failed. Retry may be attempted");
            return;
        }
        status="Completed";
        System.out.println("Job completed");
    }
    
}
