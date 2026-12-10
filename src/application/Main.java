import model.entities.Task;
import model.entities.TaskList;
import model.enums.TaskStatus;

public class Main {
    public static void main(String[] args) {

        Task task1 = new Task(1, "Study java on college vacation", "Study");
        Task task2 = new Task(2, "Implement some feature", "Work", TaskStatus.COMPLETED);
        Task task3 = new Task(3, "Reading a book", "Study", TaskStatus.COMPLETED);
        Task task4 = new Task(4, "Review a documentation", "Work");
        Task task5 = new Task(5, "Review a project", "Meeting");
        Task task6 = new Task(6, "Deploy project", "Work");
        Task task7 = new Task(7, "Reading article", "Study");

        // System.out.println(task1);
        // System.out.println(task2);

        TaskList taskList = new TaskList();
        taskList.addTask(task1);
        taskList.addTask(task2);
        taskList.addTask(task3, 0);
        taskList.addTask(task4);
        taskList.addTask(task5, 2);
        taskList.addTask(task6);
        taskList.addTask(task7);


        // 1 - Get All Tasks
        util.showTasks(taskList.getTasks());
        //taskList.forEach(System.out::println);

        // 2 - Get tasks by tag
        System.out.println("\nShow tasks by Work: ");
        Task[] tasksByTag = taskList.getTasksByTag("Work");
        util.showTasks(tasksByTag);

        // 3 - Get tasks by tag
        System.out.println("\nShow tasks by Study: ");
        util.showTasks(taskList.getTasksByTag("Study"));

        // 3 - Get tasks by tag
        System.out.println("\nShow tasks by jobs: ");
        util.showTasks(taskList.getTasksByTag("jobs"));
        

    }

    static class util {
        public static void showTasks(Task[] list) {
            for (Task item : list) {
                showTask(item);
            }
        }

        public static void showTask(Task item) {
            if (item == null) {
                return;
            }
            System.out.println(String.format("%d: %s | Tag: %s | Status: %s", item.getId(), item.getDescription(),
                    item.getTag(), item.getStatus().getValue()));
        }
    }
}
