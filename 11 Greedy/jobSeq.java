import java.util.*;
public class jobSeq {
    static class Job {
        int deadline;
        int profit;
        int id;
        public Job(int i, int d, int p) {
            deadline = d;
            profit = p;
            id = i;
        }
    }
    public static void main(String[] args) {
        int[][] jobs = {{1,200},{1,10},{1,30},{1,50}};

        ArrayList<Job> job = new ArrayList<>();
        for(int i=0;i<jobs.length;i++) {
            job.add(new Job(i, jobs[i][0],jobs[i][1]));
        }
        Collections.sort(job, (obj1, obj2)->obj2.profit-obj1.profit);

        ArrayList<Integer> ans = new ArrayList<>();
        int time = 0;
        for(int i=0; i<job.size();i++) {
            Job curr = job.get(i);
            if(curr.deadline>time) {
                ans.add(curr.id);
                time++;
            }
        }
        System.out.println("Max Jobs : "+ans.size());
    }
}
