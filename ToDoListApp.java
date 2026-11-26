
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ToDoListApp extends JFrame {

    private JTextField taskField;
    private DefaultListModel<Task> taskModel;
    private JList<Task> taskList;

    private JLabel totalLabel;
    private JLabel completedLabel;
    private JLabel pendingLabel;

    // Application colors
    private final Color GREEN = new Color(35, 125, 85);
    private final Color DARK_GREEN = new Color(25, 85, 60);
    private final Color LIGHT_GREEN = new Color(225, 243, 233);
    private final Color BACKGROUND = new Color(245, 249, 246);
    private final Color WHITE = Color.WHITE;

    // Task class
    static class Task {
        String description;
        boolean completed;

        Task(String description) {
            this.description = description;
            this.completed = false;
        }
    }

    public ToDoListApp() {

        setTitle("My To-Do List");
        setSize(750, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(BACKGROUND);
        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(25, 30, 25, 30)
        );

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JLabel title = new JLabel("My To-Do List");
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setForeground(DARK_GREEN);

        JLabel subtitle = new JLabel(
            "Organize your day, one task at a time!"
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);

        String date = LocalDate.now().format(
            DateTimeFormatter.ofPattern("dd MMMM yyyy")
        );

        JLabel dateLabel = new JLabel(date);
        dateLabel.setFont(new Font("Arial", Font.BOLD, 14));
        dateLabel.setForeground(GREEN);

        JPanel heading = new JPanel(new GridLayout(2, 1, 3, 3));
        heading.setOpaque(false);
        heading.add(title);
        heading.add(subtitle);

        header.add(heading, BorderLayout.WEST);
        header.add(dateLabel, BorderLayout.EAST);

        // STATISTICS PANEL
        JPanel statsPanel = new JPanel(
            new GridLayout(1, 3, 15, 0)
        );
        statsPanel.setOpaque(false);

        totalLabel = new JLabel("0", JLabel.CENTER);
        completedLabel = new JLabel("0", JLabel.CENTER);
        pendingLabel = new JLabel("0", JLabel.CENTER);

        statsPanel.add(createStatCard("TOTAL TASKS", totalLabel));
        statsPanel.add(createStatCard("COMPLETED", completedLabel));
        statsPanel.add(createStatCard("PENDING", pendingLabel));

        // INPUT PANEL
        JPanel inputPanel = new JPanel(new BorderLayout(10, 0));
        inputPanel.setOpaque(false);

        taskField = new JTextField();
        taskField.setFont(new Font("Arial", Font.PLAIN, 16));
        taskField.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(210, 225, 215), 1, true),
            BorderFactory.createEmptyBorder(10, 12, 10, 12)
        ));
        taskField.setToolTipText("Enter your task here");

        JButton addButton = createButton(" + Add Task", GREEN);

        inputPanel.add(taskField, BorderLayout.CENTER);
        inputPanel.add(addButton, BorderLayout.EAST);

        // TASK LIST
        taskModel = new DefaultListModel<>();
        taskList = new JList<>(taskModel);

        taskList.setFont(new Font("Arial", Font.PLAIN, 16));
        taskList.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );
        taskList.setFixedCellHeight(48);
        taskList.setBackground(WHITE);

        taskList.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(
                JList<?> list,
                Object value,
                int index,
                boolean selected,
                boolean focused
            ) {
                JLabel label = (JLabel) super.getListCellRendererComponent(
                    list, value, index, selected, focused
                );

                Task task = (Task) value;

                if (task.completed) {
                    label.setText("  \u2713  " + task.description);
                    label.setForeground(new Color(130, 145, 135));
                } else {
                    label.setText("  \u25CB  " + task.description);
                    label.setForeground(DARK_GREEN);
                }

                label.setFont(new Font("Arial", Font.PLAIN, 16));
                label.setBorder(BorderFactory.createEmptyBorder(
                    5, 10, 5, 10
                ));

                if (!selected) {
                    label.setBackground(WHITE);
                }

                return label;
            }
        });

        JScrollPane scrollPane = new JScrollPane(taskList);
        scrollPane.setBorder(new LineBorder(
            new Color(220, 230, 223), 1, true
        ));

        // ACTION BUTTONS
        JPanel actionPanel = new JPanel(
            new GridLayout(1, 3, 12, 0)
        );
        actionPanel.setOpaque(false);

        JButton completeButton = createButton(
            "Complete Task", new Color(55, 145, 100)
        );

        JButton deleteButton = createButton(
            "Delete Task", new Color(200, 75, 75)
        );

        JButton clearButton = createButton(
            "Clear All", new Color(95, 110, 105)
        );

        actionPanel.add(completeButton);
        actionPanel.add(deleteButton);
        actionPanel.add(clearButton);

        // CENTER CONTENT
        JPanel centerPanel = new JPanel(new BorderLayout(12, 12));
        centerPanel.setOpaque(false);

        JLabel listTitle = new JLabel("  Your Tasks");
        listTitle.setFont(new Font("Arial", Font.BOLD, 19));
        listTitle.setForeground(DARK_GREEN);

        centerPanel.add(listTitle, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        // FOOTER
        JLabel footer = new JLabel(
            "Stay focused. Stay productive. You can do it!",
            JLabel.CENTER
        );
        footer.setFont(new Font("Arial", Font.ITALIC, 13));
        footer.setForeground(GREEN);

        // MAIN LAYOUT
        JPanel topPanel = new JPanel(new BorderLayout(15, 15));
        topPanel.setOpaque(false);

        JPanel upperSection = new JPanel(new BorderLayout(0, 18));
        upperSection.setOpaque(false);
        upperSection.add(header, BorderLayout.NORTH);
        upperSection.add(statsPanel, BorderLayout.CENTER);

        topPanel.add(upperSection, BorderLayout.NORTH);
        topPanel.add(inputPanel, BorderLayout.SOUTH);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout(0, 12));
        bottomPanel.setOpaque(false);
        bottomPanel.add(actionPanel, BorderLayout.NORTH);
        bottomPanel.add(footer, BorderLayout.SOUTH);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // EVENT HANDLING
        addButton.addActionListener(e -> addTask());

        taskField.addActionListener(e -> addTask());

        completeButton.addActionListener(e -> completeTask());

        deleteButton.addActionListener(e -> deleteTask());

        clearButton.addActionListener(e -> clearTasks());

        updateStats();

        setVisible(true);
    }

    // CREATE STATISTICS CARD
    private JPanel createStatCard(String heading, JLabel value) {

        JPanel card = new JPanel(new GridLayout(2, 1, 5, 5));
        card.setBackground(LIGHT_GREEN);
        card.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(210, 230, 215), 1, true),
            BorderFactory.createEmptyBorder(12, 8, 12, 8)
        ));

        JLabel headingLabel = new JLabel(heading, JLabel.CENTER);
        headingLabel.setFont(
            new Font("Arial", Font.BOLD, 12)
        );
        headingLabel.setForeground(DARK_GREEN);

        value.setFont(new Font("Arial", Font.BOLD, 25));
        value.setForeground(GREEN);

        card.add(headingLabel);
        card.add(value);

        return card;
    }

    // CREATE STYLED BUTTON
    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setForeground(WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(color, 1, true),
            BorderFactory.createEmptyBorder(10, 12, 10, 12)
        ));

        return button;
    }

    // ADD TASK
    private void addTask() {

        String description = taskField.getText().trim();

        if (description.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Please enter a task!",
                "Empty Task",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        taskModel.addElement(new Task(description));
        taskField.setText("");

        updateStats();
    }

    // COMPLETE TASK
    private void completeTask() {

        int index = taskList.getSelectedIndex();

        if (index == -1) {
            JOptionPane.showMessageDialog(
                this, "Please select a task!"
            );
            return;
        }

        Task task = taskModel.getElementAt(index);
        task.completed = !task.completed;

        taskList.repaint();
        updateStats();
    }

    // DELETE TASK
    private void deleteTask() {

        int index = taskList.getSelectedIndex();

        if (index == -1) {
            JOptionPane.showMessageDialog(
                this, "Please select a task to delete!"
            );
            return;
        }

        taskModel.removeElementAt(index);
        updateStats();
    }

    // CLEAR ALL TASKS
    private void clearTasks() {

        if (taskModel.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Your task list is already empty!"
            );
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete all tasks?",
            "Confirm Clear",
            JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            taskModel.clear();
            updateStats();
        }
    }

    // UPDATE TASK COUNTERS
    private void updateStats() {

        int total = taskModel.size();
        int completed = 0;

        for (int i = 0; i < total; i++) {
            if (taskModel.getElementAt(i).completed) {
                completed++;
            }
        }

        int pending = total - completed;

        totalLabel.setText(String.valueOf(total));
        completedLabel.setText(String.valueOf(completed));
        pendingLabel.setText(String.valueOf(pending));
    }

    // MAIN METHOD
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new ToDoListApp();
        });
    }
}
