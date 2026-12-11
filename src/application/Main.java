import model.entities.Task;
import model.entities.TaskList;
import model.enums.TaskStatus;
import model.utils.Util;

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
        //Util.showTasks(taskList.getTasks());
        //System.out.println();
        // taskList.forEach(System.out::println);

        // 2 - Get tasks by tag
        //System.out.println("\nShow tasks by Work: ");
        //Task[] tasksByTag = taskList.getTasksByTag("Work");
        //Util.showTasks(tasksByTag);

        //System.out.println("\nShow tasks by Study: ");
        //Util.showTasks(taskList.getTasksByTag("Study"));

        // System.out.println("\nShow tasks by jobs: ");
        // util.showTasks(taskList.getTasksByTag("jobs"));

        // 3 - Get task by id:

        /*System.out.println("\nGet task by id: 2");
        Util.showTask(taskList.getTaskById(2));

        System.out.println("\nGet task by id: 7");
        Util.showTask(taskList.getTaskById(7));

        System.out.println("\nGet task by id: 120");
        Util.showTask(taskList.getTaskById(120));*/

        // 4 - Remove task by id
        /*int id = 3;
        System.out.println(String.format("\nRemove task id: %d", id));
        taskList.removeTaskById(id);
        Util.showTasks(taskList.getTasks());
    
        id = 6;
        System.out.println(String.format("\nRemove task id: %d", id));
        taskList.removeTaskById(id);
        Util.showTasks(taskList.getTasks());
    
        id = 7;
        System.out.println(String.format("\nRemove task id: %d", id));
        taskList.removeTaskById(id);
        Util.showTasks(taskList.getTasks());
    
        id = 120;
        System.out.println(String.format("\nRemove task id: %d", id));
        taskList.removeTaskById(id);
        Util.showTasks(taskList.getTasks());*/
        
        // 5 - Mark a task as completed by id
        /*int id = 1;
        System.out.println(String.format("\nSet task %d to completed...", id));
        Util.showTask(taskList.setTaskToComplete(id));

        id = 120;
        System.out.println(String.format("\nSet task %d to completed...", id));
        Util.showTask(taskList.setTaskToComplete(id)); */

        // 6 - Update Task data
        /*System.out.println("Update Task data: ");
        Task taskUpdate = new Task(null, "Reading working article", "Work", TaskStatus.COMPLETED);
        Util.showTask(taskList.setTaskDataById(7, taskUpdate));
        System.out.println();
        Util.showTask(taskList.setTaskDataById(120, taskUpdate));*/

        //7 - Move Task
        /*System.out.println("\nMove task 7... ");
        taskList.move(7, 1);
        Util.showTasks(taskList.getTasks());
        
        System.out.println("\nMove task 3... ");
        taskList.move(3, 5);
        Util.showTasks(taskList.getTasks());

        System.out.println("\nMove task 4... ");
        taskList.move(6, 7);
        Util.showTasks(taskList.getTasks());*/
    }
}
