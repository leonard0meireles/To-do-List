import model.entities.Task;
import model.entities.TaskList;
import model.enums.TaskStatus;

public class Main {
    public static void main(String[] args) {

        Task task1 = new Task(1, "Study java on college vacation", "Study");
        Task task2 = new Task(2, "Implement some feature", "Work", TaskStatus.COMPLETED);

        // System.out.println(task1);
        // System.out.println(task2);

        TaskList taskList = new TaskList();
        taskList.addTask(task1, null);
        taskList.addTask(task2, null);

        //util.showTasks(taskList.getTasks());
        taskList.forEach(System.out::println);

    }

    static class util {
        public static void showTasks(Task[] list) {
            for (Task item : list) {
                System.out.println(item);
            }
        }

        public static void showTask(Task item) {
            if (item == null) {
                System.out.println("Task not found.");
                return;
            }
            System.out.println(String.format("%d: %s | Tag: %s | Status: %s", item.getId(), item.getDescription(),
                    item.getTag(), item.getStatus().getValue()));
        }
    }
}
