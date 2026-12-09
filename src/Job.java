public class Job {
    private int id;
    private String name;
    private int priority;
    private String status;
    private long sequenceNumber;
    public Job(int id, String name, int priority){
        this.name=name;
        this.status="Pending";
        this.id=id;
        this.priority=priority;
    }
    public int getId(){
        return id;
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
    public long getsequenceNumber(){
        return sequenceNumber;
    }
    public void execute(){
        if(status.equals("Completed")){
            System.out.println("The job has already been completed!");
            return;
        }
        System.out.println("Executing "+name);
        status="Completed";
        System.out.println("Job completed");
    }
    
}
