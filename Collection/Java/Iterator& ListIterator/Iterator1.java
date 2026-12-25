
import java.util.*;

public class Iterator1 {
    public static void main(String args[]) {

        // 1. إنشاء ArrayList وإضافة العناصر
        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);

        // 2. إنشاء Iterator للمرور على عناصر القائمة
        Iterator<Integer> it = numbers.iterator();

        // 3. التحقق من وجود عناصر
        System.out.println(it.hasNext()); // true

        // 4. جلب أول عنصر وثاني عنصر
        System.out.println(it.next()); // 10
        //System.out.println(it.next()); // 20

        // 5. المرور على بقية العناصر
        while (it.hasNext()) {

            // جلب العنصر التالي وتخزينه في num
            int num = it.next();

            // إذا كان العنصر يساوي 20 نحذفه
            if (num == 20) {
                it.remove();
            }

            // طباعة العنصر الذي تمت قراءته
            System.out.println(num);
        }

        // 6. طباعة القائمة بعد الحذف
        System.out.println("القائمة بعد الحذف: " + numbers);
        
    }
}
