

import java.util.*;

public class LinkedHashMap1 {

    public static void main(String[] args) {

        // 1. إنشاء LinkedHashMap
        LinkedHashMap<Integer, String> students =
                new LinkedHashMap<>();

        // 2. إضافة العناصر
        students.put(1003, "Ahmad");
        students.put(1001, "Omar");
        students.put(1002, "Ali");

        System.out.println("Students: " + students);

        // 3. البحث عن قيمة
        System.out.println("Get: " + students.get(1001));

        // 4. التحقق من وجود مفتاح
        System.out.println("Contains Key: " +
                students.containsKey(1002));

        // 5. التحقق من وجود قيمة
        System.out.println("Contains Value: " +
                students.containsValue("Ali"));

        // 6. حذف عنصر
        students.remove(1003);

        // 7. عرض المفاتيح
        System.out.println("Keys: " + students.keySet());

        // 8. عرض القيم
        System.out.println("Values: " + students.values());

        // 9. عرض أزواج Key-Value
        System.out.println("Entries: " + students.entrySet());

        // 10. عدد العناصر
        System.out.println("Size: " + students.size());

        // 11. الإضافة فقط إذا لم يكن المفتاح موجودًا
        students.putIfAbsent(1003, "Ahmad");

        // 12. استبدال قيمة موجودة
        students.replace(1001, "Khaled");

        // 13. القيمة الافتراضية
        System.out.println(
                "Default: " +
                students.getOrDefault(1005, "Unknown")
        );

        // 14. المرور على العناصر
        for (Map.Entry<Integer, String> entry :
                students.entrySet()) {

            System.out.println(
                    entry.getKey() + " = " + entry.getValue()
            );
        }

        // 15. حذف جميع العناصر
        students.clear();

        // 16. التحقق من الفراغ
        System.out.println("Is Empty: " + students.isEmpty());
    }
}
