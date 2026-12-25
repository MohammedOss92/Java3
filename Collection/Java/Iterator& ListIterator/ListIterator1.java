
import java.util.*;

public class ListIterator1 {
    


    public static void main(String[] args) {

        // إنشاء ArrayList وإضافة عناصر
        ArrayList<Integer> numbers = new ArrayList<>(
            Arrays.asList(10, 20, 30, 40, 50)
        );

        System.out.println("Original List: " + numbers);

        // =================================
        // 1) Iterator - المرور للأمام
        // =================================

        Iterator<Integer> it = numbers.iterator();

        System.out.println("\nIterator:");

        while (it.hasNext()) {
            int num = it.next();
            System.out.println(num);
        }

        // =================================
        // 2) Iterator - حذف عنصر
        // =================================

        it = numbers.iterator();

        while (it.hasNext()) {
            int num = it.next();

            if (num == 30) {
                it.remove();
            }
        }

        System.out.println("\nAfter Iterator Remove:");
        System.out.println(numbers); // [10, 20, 40, 50]

        // =================================
        // 3) ListIterator - المرور للأمام
        // =================================

        ListIterator<Integer> listIt = numbers.listIterator();

        System.out.println("\nListIterator Forward:");

        while (listIt.hasNext()) {
            System.out.println(listIt.next());
        }

        // =================================
        // 4) ListIterator - المرور للخلف
        // =================================

        System.out.println("\nListIterator Backward:");

        while (listIt.hasPrevious()) {
            System.out.println(listIt.previous());
        }

        // =================================
        // 5) ListIterator - تعديل عنصر
        // =================================

        listIt = numbers.listIterator();

        while (listIt.hasNext()) {
            int num = listIt.next();

            if (num == 20) {
                listIt.set(200);
            }
        }

        System.out.println("\nAfter set:");
        System.out.println(numbers); // [10, 200, 40, 50]

        // =================================
        // 6) ListIterator - إضافة عنصر
        // =================================

        listIt = numbers.listIterator();

        while (listIt.hasNext()) {
            int num = listIt.next();

            if (num == 200) {
                listIt.add(250);
                break;
            }
        }

        System.out.println("\nAfter add:");
        System.out.println(numbers); // [10, 200, 250, 40, 50]
    }
}
