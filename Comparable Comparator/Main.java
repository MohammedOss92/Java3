
import java.util.TreeSet;

// إنشاء Student Class
class Student implements Comparable<Student> {

    String name;
    int grade;

    // Constructor
    Student(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }

    // تحديد الترتيب الطبيعي للطلاب
    @Override
    public int compareTo(Student other) {

        // المعيار الأول: العلامة تنازليًا
        int result = Integer.compare(other.grade, this.grade);

        // المعيار الثاني: الاسم عند تساوي العلامات
        if (result == 0) {
            return this.name.compareTo(other.name);
        }

        return result;
    }
}

public class Main {

    public static void main(String[] args) {

        // إنشاء TreeSet
        // سيستخدم compareTo() تلقائيًا
        TreeSet<Student> students = new TreeSet<>();

        // إضافة الطلاب
        students.add(new Student("Omar", 90));
        students.add(new Student("Ali", 95));
        students.add(new Student("Ahmad", 90));
        students.add(new Student("Khaled", 85));
        students.add(new Student("Sara", 95));

        // طباعة الطلاب حسب الترتيب الطبيعي
        for (Student s : students) {
            System.out.println(s.name + " : " + s.grade);
        }
    }
}
