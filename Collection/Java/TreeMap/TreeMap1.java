
import java.util.*;

public class Main {

    public static void main(String[] args) {

        // إنشاء TreeMap وترتيب المفاتيح تصاعديًا
        TreeMap<Integer, String> students = new TreeMap<>();

        // إضافة الطلاب
        students.put(1003, "Ahmad");
        students.put(1001, "Omar");
        students.put(1005, "Khaled");
        students.put(1002, "Ali");
        students.put(1004, "Mohammad");

        // طباعة الخريطة
        System.out.println("Students: " + students);

        // البحث عن قيمة باستخدام المفتاح
        System.out.println("Get: " + students.get(1002));

        // التحقق من وجود مفتاح
        System.out.println("Contains Key: " +
                students.containsKey(1003));

        // التحقق من وجود قيمة
        System.out.println("Contains Value: " +
                students.containsValue("Omar"));

        // أول وآخر مفتاح
        System.out.println("First Key: " + students.firstKey());
        System.out.println("Last Key: " + students.lastKey());

        // أول وآخر Entry
        System.out.println("First Entry: " + students.firstEntry());
        System.out.println("Last Entry: " + students.lastEntry());

        // المفاتيح الأقل والأعلى من 1003
        System.out.println("Lower: " + students.lowerKey(1003));
        System.out.println("Higher: " + students.higherKey(1003));

        // المفاتيح الأقل أو المساوية
        System.out.println("Floor: " + students.floorKey(1003));

        // المفاتيح الأكبر أو المساوية
        System.out.println("Ceiling: " + students.ceilingKey(1003));

        // عرض الخريطة بترتيب تنازلي
        System.out.println("Descending: " +
                students.descendingMap());

        // المفاتيح الأقل من 1003
        System.out.println("HeadMap: " +
                students.headMap(1003));

        // المفاتيح الأكبر من أو تساوي 1003
        System.out.println("TailMap: " +
                students.tailMap(1003));

        // المفاتيح من 1001 إلى أقل من 1004
        System.out.println("SubMap: " +
                students.subMap(1001, 1004));

        // حذف أول Entry
        System.out.println("Poll First: " +
                students.pollFirstEntry());

        // حذف آخر Entry
        System.out.println("Poll Last: " +
                students.pollLastEntry());

        // حذف مفتاح محدد
        students.remove(1003);

        // الحجم
        System.out.println("Size: " + students.size());

        // التحقق هل الخريطة فارغة
        System.out.println("Is Empty: " + students.isEmpty());

        // المرور على العناصر
        for (Map.Entry<Integer, String> entry :
                students.entrySet()) {

            System.out.println(
                    entry.getKey() + " = " + entry.getValue()
            );
        }

        // حذف جميع العناصر
        students.clear();
    }
}
