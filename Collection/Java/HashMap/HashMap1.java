import java.util.HashMap;
import java.util.Map;
public class HashMap1{

    public static void main(String args[]){
HashMap<Integer, String> students = new HashMap<>();

        // إضافة البيانات: Key = رقم الطالب، Value = اسمه
        students.put(1001, "Omar");
        students.put(1002, "Ali");
        students.put(1003, "Ahmad");

        // طباعة HashMap
        System.out.println(students);
        students.put(1001, "Khaled");
    System.out.println(students);
    
    System.out.println(students.get(1001)); // Khaled
System.out.println(students.get(1002)); // Ali

System.out.println(students.get(9999));

// هل المفتاح موجود؟
System.out.println(students.containsKey(1001)); // true

// هل القيمة موجودة؟
System.out.println(students.containsValue("Ali")); // true

students.remove(1002);

System.out.println(students);
students.remove(1003);  
System.out.println(students);  

// عدد العناصر
System.out.println(students.size());

// هل HashMap فارغة؟
System.out.println(students.isEmpty());

students.put(1001, "Omar");
students.put(1002, "Ali");
students.put(1003, "Ahmad");

System.out.println(students.keySet());
System.out.println(students.values());
System.out.println(students.entrySet());

for(String n : students.values()){
    System.out.println(n);
}

for (int n : students.keySet()) {
    System.out.println(n);
}
for (var entry : students.entrySet()) {
    System.out.println(entry.getKey() + " : " + entry.getValue());
}

for (Map.Entry<Integer, String> entry : students.entrySet()) {
    System.out.println(entry.getKey() + " : " + entry.getValue());
}

students.put(1001, "Omar");
System.out.println(students.getOrDefault(10018, "Unknown"));



for (var entry : students.entrySet()) {
    System.out.println(entry.getKey() + " : " + entry.getValue());
}

students.putIfAbsent(1001, "Khaled");
students.putIfAbsent(1003, "Ahmad");

System.out.println(students);
students.replace(1005, "Ahmad");
System.out.println(students);
students.clear();

System.out.println(students); // {}
System.out.println(students.isEmpty()); // true
    }
}





/*
import java.util.HashMap;
import java.util.Map;

public class HashMap1 {

    public static void main(String[] args) {

        // =====================================
        // 1. إنشاء HashMap
        // Key = رقم الطالب
        // Value = اسم الطالب
        // =====================================

        HashMap<Integer, String> students = new HashMap<>();


        // =====================================
        // 2. put() إضافة عناصر
        // =====================================

        students.put(1001, "Omar");
        students.put(1002, "Ali");
        students.put(1003, "Ahmad");

        System.out.println(students);


        // =====================================
        // 3. put() استبدال قيمة مفتاح موجود
        // =====================================

        students.put(1001, "Khaled");

        System.out.println(students);


        // =====================================
        // 4. get() الحصول على قيمة باستخدام المفتاح
        // =====================================

        System.out.println(students.get(1001)); // Khaled
        System.out.println(students.get(1002)); // Ali
        System.out.println(students.get(9999)); // null


        // =====================================
        // 5. getOrDefault()
        // إرجاع قيمة افتراضية إذا لم يوجد المفتاح
        // =====================================

        System.out.println(
            students.getOrDefault(1001, "Not Found")
        );

        System.out.println(
            students.getOrDefault(1005, "Not Found")
        );


        // =====================================
        // 6. containsKey()
        // التحقق من وجود المفتاح
        // =====================================

        System.out.println(students.containsKey(1001)); // true
        System.out.println(students.containsKey(9999)); // false


        // =====================================
        // 7. containsValue()
        // التحقق من وجود القيمة
        // =====================================

        System.out.println(students.containsValue("Ali")); // true
        System.out.println(students.containsValue("Sara")); // false


        // =====================================
        // 8. putIfAbsent()
        // إضافة قيمة إذا كان المفتاح غير موجود
        // =====================================

        students.putIfAbsent(1001, "Omar");  // لن تتغير القيمة
        students.putIfAbsent(1004, "Sara");  // ستتم الإضافة

        System.out.println(students);


        // =====================================
        // 9. replace()
        // استبدال قيمة مفتاح موجود فقط
        // =====================================

        students.replace(1002, "Mohammad");

        System.out.println(students);

        students.replace(9999, "Test"); // لن تتم الإضافة


        // =====================================
        // 10. remove()
        // حذف عنصر باستخدام المفتاح
        // =====================================

        students.remove(1003);

        System.out.println(students);


        // =====================================
        // 11. size()
        // معرفة عدد أزواج Key و Value
        // =====================================

        System.out.println(students.size());


        // =====================================
        // 12. isEmpty()
        // التحقق هل HashMap فارغة
        // =====================================

        System.out.println(students.isEmpty());


        // =====================================
        // 13. keySet()
        // الحصول على جميع المفاتيح
        // =====================================

        System.out.println(students.keySet());


        // =====================================
        // 14. values()
        // الحصول على جميع القيم
        // =====================================

        System.out.println(students.values());


        // =====================================
        // 15. entrySet()
        // الحصول على المفاتيح والقيم معًا
        // =====================================

        System.out.println(students.entrySet());


        // =====================================
        // 16. for-each باستخدام keySet()
        // المرور على المفاتيح فقط
        // =====================================

        for (int id : students.keySet()) {
            System.out.println(id);
        }


        // =====================================
        // 17. for-each باستخدام values()
        // المرور على القيم فقط
        // =====================================

        for (String name : students.values()) {
            System.out.println(name);
        }


        // =====================================
        // 18. for-each باستخدام entrySet()
        // المرور على المفتاح والقيمة معًا
        // =====================================

        for (Map.Entry<Integer, String> entry : students.entrySet()) {

            // الحصول على المفتاح
            int id = entry.getKey();

            // الحصول على القيمة
            String name = entry.getValue();

            System.out.println(id + " : " + name);
        }


        // =====================================
        // 19. clear()
        // حذف جميع العناصر
        // =====================================

        students.clear();

        System.out.println(students); // {}
        System.out.println(students.isEmpty()); // true

    }
}
*/
