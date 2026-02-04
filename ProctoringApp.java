import java.util.ArrayList;
import java.util.List;

interface ProctoringTask 
{
    void executeTask(); 
}
class IdentityCheck implements ProctoringTask
{
    @Override
    public void executeTask()
    {
        System.out.println("Identity verified via Biometrics.");
    }
}

class EnvironmentCheck implements ProctoringTask {
    @Override 
    public void executeTask()
    {
        System.out.println("Environment scanned for prohibited items.");
    }
}
class BehaviorCheck implements ProctoringTask 
{
    @Override 
    public void executeTask()
    {
        System.out.println("Continuous AI behavior monitoring active.");
    }
}
class ProctoringController 
{
    private final List<ProctoringTask> pipeline = new ArrayList<>();
    public void addComponent(ProctoringTask task)
    {
        pipeline.add(task);
    }
    public void startProcess()
    {
        System.out.println("Starting Exam Proctoring");
        for (ProctoringTask task : pipeline) 
        {
            task.executeTask();
        }
        System.out.println("Monitoring Finished");
    }
}
public class ProctoringApp
{
    public static void main(String[] args)
    {
        ProctoringController controller = new ProctoringController();
        controller.addComponent(new IdentityCheck());
        controller.addComponent(new EnvironmentCheck());
        controller.addComponent(new BehaviorCheck());
        controller.startProcess();
    }
}