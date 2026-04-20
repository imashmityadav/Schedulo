import java.io.*;
import java.util.*;

public class TaskManager {
    private List<Task> tasks = new ArrayList<>();
    private final String filePath = "tasks.txt";

    public void addTask(Task task) {
        tasks.add(task);
        saveTasks();
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public void loadTasks() {
        tasks.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(" \\| ");
                if (parts.length == 2) {
                    tasks.add(new Task(parts[1], parts[0]));
                }
            }
        } catch (IOException ignored) {}
    }

    public void saveTasks() {
        try (PrintWriter writer = new PrintWriter(filePath)) {
            for (Task task : tasks) {
                writer.println(task.toString());
            }
        } catch (IOException ignored) {}
    }
}