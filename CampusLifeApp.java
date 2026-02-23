import java.util.ArrayList;

public class CampusLifeApp {
    public static void main(String[] args) {

        // 1) Courses
        Course oop = new Course("OOP", "Dr. Lee", 6);
        Course discrete = new Course("Discrete Math", "Dr. Smith", 3);
        Course english = new Course("English", "Ms. Brown", 3);

        ArrayList<Course> courses = new ArrayList<>();
        courses.add(oop);
        courses.add(discrete);
        courses.add(english);

        // 2) Assignments (4–6)
        ArrayList<AssignmentTask> tasks = new ArrayList<>();
        tasks.add(new AssignmentTask("Lab 2", oop, 3, 1));
        tasks.add(new AssignmentTask("Project milestone", oop, 6, 5));
        tasks.add(new AssignmentTask("Problem set #3", discrete, 4, 2));
        tasks.add(new AssignmentTask("Reading + summary", english, 2, 0));
        tasks.add(new AssignmentTask("Quiz prep", english, 2, 3));

        // 3) Study sessions (3–5)
        ArrayList<StudySession> sessions = new ArrayList<>();
        sessions.add(new StudySession(oop, 90));
        sessions.add(new StudySession(oop, 60));
        sessions.add(new StudySession(discrete, 120));
        sessions.add(new StudySession(english, 45));

        // Print courses
        System.out.println("=== COURSES ===");
        for (Course c : courses) {
            System.out.println(c);
        }

        // Print assignments and highlight urgent
        System.out.println("\n=== ASSIGNMENTS ===");
        for (AssignmentTask t : tasks) {
            if (t.isUrgent()) {
                System.out.println("[URGENT] " + t);
            } else {
                System.out.println(t);
            }
        }

        // Total estimated hours remaining (incomplete)
        int remainingHours = 0;
        for (AssignmentTask t : tasks) {
            if (!t.isCompleted()) {
                remainingHours += t.getEstimatedHours();
            }
        }
        System.out.println("\nTotal estimated hours remaining: " + remainingHours);

        // Total study time per course (hours)
        System.out.println("\n=== STUDY TIME PER COURSE (hours) ===");
        for (Course c : courses) {
            double totalHours = 0.0;
            for (StudySession s : sessions) {
                if (s.getCourse().getName().equals(c.getName())) {
                    totalHours += s.hours();
                }
            }
            System.out.println(c.getName() + ": " + totalHours);
        }

        // Mark one assignment completed and reprint key results
        System.out.println("\n=== UPDATE ===");
        AssignmentTask updated = tasks.get(0); // например Lab 2
        updated.markCompleted();
        System.out.println("Marked as completed: " + updated);

        int newRemainingHours = 0;
        for (AssignmentTask t : tasks) {
            if (!t.isCompleted()) {
                newRemainingHours += t.getEstimatedHours();
            }
        }
        System.out.println("New remaining estimated hours: " + newRemainingHours);
    }
}