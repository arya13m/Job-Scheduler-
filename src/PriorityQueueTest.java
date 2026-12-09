import java.util.PriorityQueue;
public class PriorityQueueTest {
    public static void main(String[]args){
        PriorityQueue<Job> queue=new PriorityQueue<>((firstJob,secondJob)->firstJob.getPriority()-secondJob.getPriority());
        Job job1=new Job(101, "Welcome Email", 3);
        Job job2=new Job(102, "Send requests", 1);
        Job job3=new Job(103, "Backup System", 2);
        queue.add(job1);
        queue.add(job2);
        queue.add(job3);
        System.out.println("Jobs executing by priority: ");
        while(!queue.isEmpty()){
            Job currentJob=queue.poll();
             currentJob.execute();
               }


    }
}
