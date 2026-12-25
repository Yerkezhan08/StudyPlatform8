
import javax.swing.*;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class Main {

    private static final CourseService courseService = new CourseService();
    private static final Course course =
        new Course("Online Learning Platform");

    private static DefaultListModel<Lesson> listModel;
    private static JList<Lesson> lessonList;
    private static JLabel progressLabel;
    private static JLabel statusLabel;
    private static JComboBox<String> filterBox;

    // Сұрыптау батырмасы басылғанын анықтау
    private static boolean sorted = false;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::createWindow);
    }

    private static void createWindow() {
        JFrame frame = new JFrame("Study Platform");
        frame.setSize(900, 650);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(new Color(240, 245, 250));
        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        JLabel title = new JLabel("Online Learning Platform");
        title.setFont(new Font("Arial", Font.BOLD, 28));

        JLabel subtitle = new JLabel("Сабақтарды басқару жүйесі");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 16));

        statusLabel = new JLabel("Курс күйі: " + course.getStatus());
        statusLabel.setFont(new Font("Arial", Font.BOLD, 14));

        JPanel header = new JPanel(new GridLayout(3, 1, 5, 5));
        header.setOpaque(false);
        header.add(title);
        header.add(subtitle);
        header.add(statusLabel);

        listModel = new DefaultListModel<>();
        lessonList = new JList<>(listModel);
        lessonList.setFont(new Font("Arial", Font.PLAIN, 15));
        lessonList.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );
        lessonList.setFixedCellHeight(65);

        JScrollPane scrollPane = new JScrollPane(lessonList);
        scrollPane.setBorder(
            BorderFactory.createTitledBorder("Оқу сабақтары")
        );

        progressLabel = new JLabel("Курс прогресі: 0%");
        progressLabel.setFont(new Font("Arial", Font.BOLD, 18));

        filterBox = new JComboBox<>(
            new String[]{
                "Барлық сабақтар",
                "Аяқталған сабақтар"
            }
        );

        filterBox.addActionListener(e -> refreshLessons());

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.add(header, BorderLayout.WEST);
        topPanel.add(filterBox, BorderLayout.EAST);

        JButton addButton = new JButton("Сабақ қосу");
        JButton completeButton =
            new JButton("Аяқталды деп белгілеу");
        JButton sortButton =
            new JButton("Аты бойынша сұрыптау");
        JButton publishButton =
            new JButton("Курсты жариялау");

        addButton.addActionListener(e -> addLesson());

        completeButton.addActionListener(e -> completeLesson());

        sortButton.addActionListener(e -> {
            sorted = true;
            refreshLessons();
        });

        publishButton.addActionListener(e -> publishCourse());

        JPanel buttons = new JPanel(new GridLayout(2, 2, 10, 10));
        buttons.setOpaque(false);
        buttons.add(addButton);
        buttons.add(completeButton);
        buttons.add(sortButton);
        buttons.add(publishButton);

        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        bottomPanel.setOpaque(false);
        bottomPanel.add(progressLabel, BorderLayout.NORTH);
        bottomPanel.add(buttons, BorderLayout.CENTER);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        frame.add(mainPanel);

        refreshLessons();
        frame.setVisible(true);
    }

    private static void addLesson() {
        JTextField titleField = new JTextField();
        JTextField durationField = new JTextField();

        String[] levels = {
            "Beginner",
            "Medium",
            "Advanced"
        };

        JComboBox<String> levelBox = new JComboBox<>(levels);

        JPanel form = new JPanel(new GridLayout(3, 2, 8, 8));

        form.add(new JLabel("Сабақ атауы:"));
        form.add(titleField);

        form.add(new JLabel("Ұзақтығы (минут):"));
        form.add(durationField);

        form.add(new JLabel("Қиындық деңгейі:"));
        form.add(levelBox);

        int result = JOptionPane.showConfirmDialog(
            null,
            form,
            "Жаңа сабақ қосу",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        String title = titleField.getText().trim();

        try {
            int duration = Integer.parseInt(
                durationField.getText().trim()
            );

            if (title.isEmpty() || duration <= 0) {
                JOptionPane.showMessageDialog(
                    null,
                    "Сабақ атауын және дұрыс ұзақтығын енгізіңіз."
                );
                return;
            }

            String level = (String) levelBox.getSelectedItem();

            courseService.addLesson(
                new Lesson(title, duration, level)
            );

            refreshLessons();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                null,
                "Ұзақтығын санмен енгізіңіз."
            );
        }
    }

    private static void completeLesson() {
        Lesson selected = lessonList.getSelectedValue();

        if (selected == null) {
            JOptionPane.showMessageDialog(
                null,
                "Алдымен сабақты таңдаңыз."
            );
            return;
        }

        if (selected.isCompleted()) {
            JOptionPane.showMessageDialog(
                null,
                "Бұл сабақ бұрын аяқталған."
            );
            return;
        }

        selected.markCompleted();
        refreshLessons();
    }

    private static void publishCourse() {
        if (course.getStatus() == CourseStatus.PUBLISHED) {
            JOptionPane.showMessageDialog(
                null,
                "Курс бұрын жарияланған!"
            );
            return;
        }

        int result = JOptionPane.showConfirmDialog(
            null,
            "Курсты жариялағыңыз келе ме?",
            "Курсты жариялау",
            JOptionPane.YES_NO_OPTION
        );

        if (result == JOptionPane.YES_OPTION) {
            course.publish();

            statusLabel.setText(
                "Курс күйі: " + course.getStatus()
            );

            JOptionPane.showMessageDialog(
                null,
                "Курс сәтті жарияланды!"
            );
        }
    }

    private static void refreshLessons() {
        listModel.clear();

        List<Lesson> lessons;

        if (filterBox != null &&
            filterBox.getSelectedIndex() == 1) {

            lessons = courseService.getCompletedLessons();

        } else if (sorted) {

            lessons = courseService.getSortedLessons();

        } else {

            lessons = courseService.getAllLessons();
        }

        for (Lesson lesson : lessons) {
            listModel.addElement(lesson);
        }

        progressLabel.setText(
            "Курс прогресі: " +
            courseService.getProgressPercent() + "%"
        );

        lessonList.setCellRenderer(
            (list, lesson, index, selected, focus) -> {

                String completion = lesson.isCompleted()
                    ? "Аяқталды"
                    : "Орындалуда";

                String time = lesson.getCompletionTime() == null
                    ? ""
                    : " | " + lesson.getCompletionTime().format(
                        DateTimeFormatter.ofPattern(
                            "dd.MM.yyyy HH:mm"
                        )
                    );

                JLabel label = new JLabel(
                    "<html><b>" + lesson.getTitle() +
                    "</b><br>" +
                    lesson.getDuration() + " минут | " +
                    lesson.getDifficultyLevel() + " | " +
                    completion + time +
                    "</html>"
                );

                label.setOpaque(true);

                label.setBorder(
                    BorderFactory.createEmptyBorder(5, 10, 5, 10)
                );

                label.setBackground(
                    selected
                        ? new Color(200, 220, 240)
                        : Color.WHITE
                );

                return label;
            }
        );
    }
}
