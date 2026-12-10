
import java.util.PriorityQueue;
import java.util.Collections;

public class PriorityQueue1 {

    public static void main(String[] args) {

        // =====================================
        // 1. إنشاء Min PriorityQueue
        // =====================================

        // أصغر رقم له الأولوية
        PriorityQueue<Integer> nums = new PriorityQueue<>();

        // =====================================
        // 2. إضافة العناصر
        // =====================================

        nums.add(50);       // إضافة عنصر
        nums.add(10);
        nums.add(30);
        nums.offer(20);     // إضافة عنصر باستخدام offer
        nums.add(40);

        // =====================================
        // 3. طباعة PriorityQueue
        // =====================================

        // ملاحظة: الطباعة لا تضمن الترتيب التصاعدي
        System.out.println("PriorityQueue: " + nums);

        // =====================================
        // 4. معرفة العنصر صاحب الأولوية
        // =====================================

        System.out.println("Peek: " + nums.peek());
        // عرض أصغر عنصر دون حذفه

        // =====================================
        // 5. حذف العنصر صاحب الأولوية
        // =====================================

        System.out.println("Poll: " + nums.poll());
        // عرض وحذف أصغر عنصر

        // =====================================
        // 6. معرفة عدد العناصر
        // =====================================

        System.out.println("Size: " + nums.size());

        // =====================================
        // 7. التحقق هل PriorityQueue فارغة
        // =====================================

        System.out.println("Is Empty: " + nums.isEmpty());

        // =====================================
        // 8. البحث عن عنصر
        // =====================================

        System.out.println("Contains 30: " + nums.contains(30));

        // =====================================
        // 9. حذف عنصر محدد بالقيمة
        // =====================================

        nums.remove(30);
        // حذف الرقم 30 وليس بالضرورة العنصر صاحب الأولوية

        // =====================================
        // 10. عرض العناصر باستخدام for-each
        // =====================================

        System.out.println("Elements:");

        for (int num : nums) {
            System.out.println(num);
        }

        // =====================================
        // 11. إخراج العناصر حسب الأولوية
        // =====================================

        System.out.println("Poll All:");

        while (!nums.isEmpty()) {

            // كل مرة نحذف أصغر عنصر
            System.out.println(nums.poll());
        }

        // =====================================
        // 12. إضافة عناصر مرة أخرى
        // =====================================

        nums.add(40);
        nums.add(10);
        nums.add(30);

        // =====================================
        // 13. إنشاء PriorityQueue أخرى
        // =====================================

        PriorityQueue<Integer> other = new PriorityQueue<>();

        other.add(5);
        other.add(15);

        // =====================================
        // 14. إضافة جميع عناصر المجموعة الثانية
        // =====================================

        nums.addAll(other);

        System.out.println("After addAll: " + nums);

        // =====================================
        // 15. تحويل PriorityQueue إلى Array
        // =====================================

        Integer[] arr = nums.toArray(new Integer[0]);

        System.out.println("Array:");

        for (int num : arr) {
            System.out.println(num);
        }

        // =====================================
        // 16. مسح جميع العناصر
        // =====================================

        nums.clear();

        System.out.println("After Clear: " + nums);

        // =====================================
        // 17. إنشاء Max PriorityQueue
        // =====================================

        // أكبر رقم له الأولوية
        PriorityQueue<Integer> maxNums =
                new PriorityQueue<>(Collections.reverseOrder());

        // إضافة العناصر
        maxNums.add(30);
        maxNums.add(10);
        maxNums.add(50);
        maxNums.add(20);
        maxNums.add(40);

        // عرض أكبر عنصر دون حذفه
        System.out.println("Max Peek: " + maxNums.peek());

        // إخراج العناصر من الأكبر إلى الأصغر
        System.out.println("Max PriorityQueue:");

        while (!maxNums.isEmpty()) {
            System.out.println(maxNums.poll());
        }

        // =====================================
        // 18. معرفة Time Complexity
        // =====================================

        // add()          O(log n)
        // offer()        O(log n)
        // peek()         O(1)
        // poll()         O(log n)
        // remove()       O(log n) عند حذف الرأس
        // remove(value)  O(n)
        // contains()     O(n)
        // size()         O(1)
        // isEmpty()      O(1)
        // clear()        O(n)
        // addAll()       يعتمد على حجم المجموعة المضافة
        // toArray()      O(n)

        // Space Complexity = O(n)
    }
}
