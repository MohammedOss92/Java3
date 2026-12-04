
import java.util.TreeSet

fun main() {

    // =====================================
    // 1. إنشاء TreeSet وإضافة العناصر
    // =====================================

    val nums = TreeSet<Int>()

    nums.add(50)
    nums.add(20)
    nums.add(40)
    nums.add(10)
    nums.add(20) // لن تضاف لأنها مكررة

    println(nums) // [10, 20, 40, 50]

    // إضافة عنصر جديد
    nums.add(5)

    println(nums) // [5, 10, 20, 40, 50]


    // =====================================
    // 2. البحث عن عنصر
    // =====================================

    println(nums.contains(30)) // false
    println(nums.contains(20)) // true


    // =====================================
    // 3. حذف عنصر
    // =====================================

    println(nums.remove(20)) // true

    println(nums) // [5, 10, 40, 50]


    // =====================================
    // 4. عدد العناصر والتحقق من المجموعة
    // =====================================

    println(nums.size)      // 4
    println(nums.isEmpty()) // false


    // =====================================
    // 5. أصغر وأكبر عنصر
    // =====================================

    println(nums.first()) // 5
    println(nums.last())  // 50


    // =====================================
    // 6. lower و higher
    // =====================================

    // أكبر عنصر أصغر من 30
    println(nums.lower(30)) // 10

    // أصغر عنصر أكبر من 30
    println(nums.higher(30)) // 40


    // =====================================
    // 7. floor و ceiling
    // =====================================

    // أكبر عنصر أصغر من أو يساوي 30
    println(nums.floor(30)) // 10

    // أصغر عنصر أكبر من أو يساوي 30
    println(nums.ceiling(30)) // 40


    // =====================================
    // 8. pollFirst و pollLast
    // =====================================

    // حذف وإرجاع أكبر عنصر
    println(nums.pollLast()) // 50

    // حذف وإرجاع أصغر عنصر
    println(nums.pollFirst()) // 5

    println(nums) // [10, 40]


    // =====================================
    // 9. descendingSet
    // =====================================

    // عرض العناصر بترتيب تنازلي
    println(nums.descendingSet()) // [40, 10]

    // المجموعة الأصلية تبقى مرتبة تصاعديًا
    println(nums) // [10, 40]


    // =====================================
    // 10. Iterator
    // =====================================

    val it = nums.iterator()

    // المرور على العناصر تصاعديًا
    while (it.hasNext()) {
        println(it.next())
    }


    // =====================================
    // 11. descendingIterator
    // =====================================

    val descIt = nums.descendingIterator()

    // المرور على العناصر تنازليًا
    while (descIt.hasNext()) {
        println(descIt.next())
    }


    // =====================================
    // 12. addAll
    // =====================================

    val nums3 = TreeSet<Int>()
    val nums4 = TreeSet<Int>()

    // إضافة عناصر المجموعة الأولى
    nums3.addAll(listOf(10, 20, 30))

    // إضافة عناصر المجموعة الثانية
    nums4.addAll(listOf(30, 40, 50))

    // إضافة جميع عناصر nums4 إلى nums3
    nums3.addAll(nums4)

    println(nums3) // [10, 20, 30, 40, 50]


    // =====================================
    // 13. retainAll
    // =====================================

    val nums5 = TreeSet<Int>()
    val nums6 = TreeSet<Int>()

    nums5.addAll(listOf(10, 20, 30))
    nums6.addAll(listOf(30, 40, 50))

    // الاحتفاظ بالعناصر المشتركة فقط
    nums5.retainAll(nums6)

    println(nums5) // [30]


    // =====================================
    // 14. removeAll
    // =====================================

    val nums7 = TreeSet<Int>()
    val nums8 = TreeSet<Int>()

    nums7.addAll(listOf(10, 20, 30, 40))
    nums8.addAll(listOf(20, 40))

    // حذف عناصر nums8 من nums7
    nums7.removeAll(nums8)

    println(nums7) // [10, 30]


    // =====================================
    // 15. containsAll
    // =====================================

    val nums9 = TreeSet<Int>()
    val nums10 = TreeSet<Int>()

    nums9.addAll(listOf(10, 20, 30, 40))
    nums10.addAll(listOf(20, 40))

    // التحقق من وجود جميع عناصر nums10 في nums9
    println(nums9.containsAll(nums10)) // true


    // =====================================
    // 16. clear
    // =====================================

    // حذف جميع العناصر
    nums9.clear()

    println(nums9) // []

    // التحقق من أن المجموعة فارغة
    println(nums9.isEmpty()) // true
}
