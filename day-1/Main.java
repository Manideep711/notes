import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Course[] courses = new Course[4];

        for (int i = 0; i < 4; i++) {
            int id = sc.nextInt();
            sc.nextLine();
            String name = sc.nextLine();
            String admin = sc.nextLine();
            int quiz = sc.nextInt();
            int handson = sc.nextInt();
            sc.nextLine();

            courses[i] = new Course(id, name, admin, quiz, handson);
        }

        String adminInput = sc.nextLine();
        int handsonInput = sc.nextInt();

        // Method 1
        int avg = findAvgOfQuizByAdmin(courses, adminInput);
        if (avg != 0) {
            System.out.println(avg);
        } else {
            System.out.println("No Course found.");
        }

        // Method 2
        Course[] result = sortCourseByHandsOn(courses, handsonInput);
        if (result != null) {
            for (Course c : result) {
                System.out.println(c.getCourseName());
            }
        } else {
            System.out.println("No Course found with mentioned attribute.");
        }
    }

    public static int findAvgOfQuizByAdmin(Course[] courses, String admin) {
        int sum = 0, count = 0;

        for (Course c : courses) {
            if (c.getCourseAdmin().equalsIgnoreCase(admin)) {
                sum += c.getQuiz();
                count++;
            }
        }

        return (count == 0) ? 0 : sum / count;
    }

    public static Course[] sortCourseByHandsOn(Course[] courses, int value) {
        List<Course> list = new ArrayList<>();

        for (Course c : courses) {
            if (c.getHandson() < value) {
                list.add(c);
            }
        }

        if (list.isEmpty()) {
            return null;
        }

        Collections.sort(list, (a, b) -> a.getHandson() - b.getHandson());

        return list.toArray(new Course[0]);
    }
}