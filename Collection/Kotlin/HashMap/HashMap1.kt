
fun main() {

    // =====================================
    // 1. إنشاء HashMap
    // Key = رقم الطالب (Int)
    // Value = اسم الطالب (String)
    // =====================================

    val students = HashMap<Int, String>()


    // =====================================
    // 2. put() إضافة البيانات
    // =====================================

    students.put(1001, "Omar")
    students.put(1002, "Ali")
    students.put(1003, "Ahmad")

    // طباعة HashMap
    println(students)


    // =====================================
    // 3. put() إضافة طالب جديد
    // =====================================

    students.put(1004, "Khaled")

    println(students)


    // =====================================
    // 4. الإضافة باستخدام [] 
    // =====================================

    students[1005] = "Khaleddd"

    println(students)


    // =====================================
    // 5. get() الحصول على القيمة باستخدام المفتاح
    // =====================================

    println(students.get(1001)) // Omar

    // طريقة مختصرة باستخدام []
    println(students[1001]) // Omar


    // =====================================
    // 6. containsKey()
    // التحقق من وجود المفتاح
    // =====================================

    println(students.containsKey(1001)) // true

    println(students.containsKey(9999)) // false


    // =====================================
    // 7. containsValue()
    // التحقق من وجود القيمة
    // =====================================

    println(students.containsValue("Ali")) // true

    println(students.containsValue("Sara")) // false


    // =====================================
    // 8. remove()
    // حذف عنصر باستخدام المفتاح
    // =====================================

    students.remove(1002)

    println(students)


    // =====================================
    // 9. remove(key, value)
    // حذف الزوج إذا تطابق المفتاح والقيمة
    // =====================================

    students.remove(1003, "Ahmad")

    println(students)


    // =====================================
    // 10. size
    // معرفة عدد أزواج المفتاح والقيمة
    // =====================================

    println(students.size)


    // =====================================
    // 11. isEmpty()
    // التحقق هل HashMap فارغة
    // =====================================

    println(students.isEmpty())


    // =====================================
    // 12. keys
    // الحصول على جميع المفاتيح
    // =====================================

    println(students.keys)


    // =====================================
    // 13. values
    // الحصول على جميع القيم
    // =====================================

    println(students.values)


    // =====================================
    // 14. entries
    // الحصول على المفاتيح والقيم معًا
    // =====================================

    println(students.entries)


    // =====================================
    // 15. for-each باستخدام keys
    // المرور على أرقام الطلاب فقط
    // =====================================

    for (id in students.keys) {

        println(id)
    }


    // =====================================
    // 16. for-each باستخدام values
    // المرور على أسماء الطلاب فقط
    // =====================================

    for (name in students.values) {

        println(name)
    }


    // =====================================
    // 17. for-each باستخدام entries
    // المرور على المفتاح والقيمة معًا
    // =====================================

    for (entry in students.entries) {

        // الحصول على رقم الطالب
        val id = entry.key

        // الحصول على اسم الطالب
        val name = entry.value

        // طباعة الرقم والاسم
        println("$id : $name")
    }


    // =====================================
    // 18. clear()
    // حذف جميع العناصر
    // =====================================

    // students.clear()

    // طباعة HashMap بعد الحذف
    // println(students)

    // التحقق هل أصبحت فارغة
    // println(students.isEmpty())


val studentss = HashMap<Int, String>()

studentss[1001] = "Omar"
studentss[1002] = "Ali"

// المفتاح موجود
println(studentss.getOrDefault(1001, "Unknown")) // Omar

// المفتاح غير موجود
println(studentss.getOrDefault(1003, "Unknown")) // Unknown
studentss[1001] = "Omar"
println(studentss.getOrDefault(1002, "Ali"))

val name = studentss.getOrPut(1002) { "Ali" }

println(name)      // Ali
println(studentss)




val namee =studentss.getOrPut(1002) { "Ahmad" } 
println(studentss)


val students2 = HashMap<Int, String>()

students2[1001] = "Omar"

students2.getOrPut(1002) { "Ali" }
students2.getOrPut(1003) { "Ahmad" }
students2.getOrPut(1002) { "Khaled" }

println(students2)
println(students2.size)

/*المقارنة getOrDefault getOrPut
المفتاح موجود ترجع قيمته ترجع قيمته
المفتاح غير موجود ترجع القيمة الافتراضية تضيف القيمة وترجعها
تعدّل HashMap؟ لا نعم، عند غياب المفتاح*/
}
