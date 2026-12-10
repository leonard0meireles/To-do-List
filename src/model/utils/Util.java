package model.utils;

import model.entities.Task;

public class Util {

    public static void showTasks(Task[] list) {
        for (Task item : list) {
            showTask(item);
        }
    }

    public static void showTask(Task item) {
        if (item == null) {
            System.out.println("Task not found");
            return;
        }
        System.out.println(String.format("%d: %s | Tag: %s | Status: %s", item.getId(), item.getDescription(),
                item.getTag(), item.getStatus().getValue()));
    }
}
