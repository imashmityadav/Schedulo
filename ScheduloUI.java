import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ScheduloUI {
    private TaskManager manager = new TaskManager();
    private DefaultListModel<String> listModel = new DefaultListModel<>();

    public void launch() {
        manager.loadTasks();
        JFrame frame = new JFrame("Schedulo – Task Manager");
        JTextField titleField = new JTextField(20);
        JComboBox<String> priorityBox = new JComboBox<>(new String[]{"High", "Medium", "Low"});
        JButton addButton = new JButton("Add Task");
        JList<String> taskList = new JList<>(listModel);

        for (Task task : manager.getTasks()) {
            listModel.addElement(task.toString());
        }

        addButton.addActionListener(e -> {
            String title = titleField.getText().trim();
            String priority = (String) priorityBox.getSelectedItem();
            if (!title.isEmpty()) {
                Task task = new Task(title, priority);
                manager.addTask(task);
                listModel.addElement(task.toString());
                titleField.setText("");
            }
        });

        frame.setLayout(new FlowLayout());
        frame.add(new JLabel("Task:"));
        frame.add(titleField);
        frame.add(new JLabel("Priority:"));
        frame.add(priorityBox);
        frame.add(addButton);
        frame.add(new JScrollPane(taskList));

        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
