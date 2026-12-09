import model.entities.Task;
import model.entities.TaskList;
import model.enums.TaskStatus;

public class Main {
    public static void main(String[] args) {
        
        Task task1 = new Task(1, "Study java on college vacation", "Study");
        Task task2 = new Task(2, "Implement some feature", "Work", TaskStatus.COMPLETED);

        System.out.println(task1);
        System.out.println(task2);

        TaskList taskList = new TaskList();        
    }
}
