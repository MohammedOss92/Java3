
import java.util.Queue;
import java.util.LinkedList;

public class Queu1 {

    public static void main(String[] args) {

        // إنشاء Queue باستخدام LinkedList
        Queue<Integer> nums = new LinkedList<>();

        // إضافة العناصر (FIFO)
        nums.offer(10);
        nums.offer(20);
        nums.offer(30);

        // طباعة Queue
        System.out.println(nums); // [10, 20, 30]

        // معرفة عدد العناصر
        System.out.println(nums.size()); // 3

        // التحقق هل Queue فارغة
        System.out.println(nums.isEmpty()); // false

        // التحقق من وجود عنصر
        System.out.println(nums.contains(20)); // true

        // عرض أول عنصر دون حذفه
        System.out.println(nums.peek()); // 10

        // حذف أول عنصر وإرجاعه
        System.out.println(nums.poll()); // 10

        // طباعة العناصر بعد الحذف
        System.out.println(nums); // [20, 30]

        // إضافة عنصر جديد
        nums.add(40);

        // طباعة Queue
        System.out.println(nums); // [20, 30, 40]

        // حذف عنصر محدد
        nums.remove(30);

        // طباعة Queue
        System.out.println(nums); // [20, 40]

        // حذف وإخراج العناصر حسب FIFO
        while (!nums.isEmpty()) {
            System.out.println(nums.poll());
        }

        // التحقق هل أصبحت فارغة
        System.out.println(nums.isEmpty()); // true

        // حذف جميع العناصر المتبقية
        nums.clear();

    }
}
