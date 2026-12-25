
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class CourseService {

    private List<Lesson> lessons = new ArrayList<>();

    public void addLesson(Lesson lesson) {
        lessons.add(lesson);
    }

    // Сабақтарды бастапқы қосылған ретімен алу
    public List<Lesson> getAllLessons() {
        return new ArrayList<>(lessons);
    }

    // Сабақтарды аты бойынша сұрыптау
    public List<Lesson> getSortedLessons() {
        List<Lesson> sorted = new ArrayList<>(lessons);
        sorted.sort(Comparator.comparing(
            Lesson::getTitle,
            String.CASE_INSENSITIVE_ORDER
        ));
        return sorted;
    }

    // Аяқталған сабақтарды алу
    public List<Lesson> getCompletedLessons() {
        List<Lesson> completed = new ArrayList<>();

        for (Lesson lesson : lessons) {
            if (lesson.isCompleted()) {
                completed.add(lesson);
            }
        }

        return completed;
    }

    // Курс прогресін есептеу
    public int getProgressPercent() {
        if (lessons.isEmpty()) {
            return 0;
        }

        int completedCount = 0;

        for (Lesson lesson : lessons) {
            if (lesson.isCompleted()) {
                completedCount++;
            }
        }

        return (int) Math.round((double) completedCount * 100 / lessons.size());
    }
}
