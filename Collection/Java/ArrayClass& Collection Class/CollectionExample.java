
import java.util.*;

public class CollectionExample {

    public static void main(String[] args) {

        // 1) إنشاء قائمة
        ArrayList<Integer> numbers = new ArrayList<>(
            Arrays.asList(30, 10, 40, 20, 10)
        );

        System.out.println("Original: " + numbers);

        // 2) sort - ترتيب تصاعدي
        Collections.sort(numbers);
        System.out.println("Sort: " + numbers);

        // 3) reverse - عكس الترتيب
        Collections.reverse(numbers);
        System.out.println("Reverse: " + numbers);

        // 4) shuffle - خلط العناصر عشوائياً
        Collections.shuffle(numbers);
        System.out.println("Shuffle: " + numbers);

        // إعادة الترتيب لتسهيل عمليات البحث
        Collections.sort(numbers);

        // 5) binarySearch - البحث عن عنصر
        int index = Collections.binarySearch(numbers, 20);
        System.out.println("Binary Search: " + index);

        // 6) min - أصغر عنصر
        System.out.println("Min: " + Collections.min(numbers));

        // 7) max - أكبر عنصر
        System.out.println("Max: " + Collections.max(numbers));

        // 8) frequency - عدد مرات التكرار
        System.out.println(
            "Frequency of 10: " +
            Collections.frequency(numbers, 10)
        );

        // 9) swap - تبديل عنصرين
        Collections.swap(numbers, 0, 2);
        System.out.println("Swap: " + numbers);

        // 10) rotate - تدوير العناصر
        Collections.rotate(numbers, 1);
        System.out.println("Rotate: " + numbers);

        // 11) fill - استبدال جميع العناصر بقيمة واحدة
        ArrayList<Integer> filled = new ArrayList<>(
            Arrays.asList(1, 2, 3, 4)
        );

        Collections.fill(filled, 7);
        System.out.println("Fill: " + filled);

        // 12) copy - نسخ عناصر قائمة إلى أخرى
        ArrayList<Integer> source = new ArrayList<>(
            Arrays.asList(5, 10, 15)
        );

        ArrayList<Integer> destination = new ArrayList<>(
            Arrays.asList(0, 0, 0)
        );

        Collections.copy(destination, source);
        System.out.println("Copy: " + destination);

        // 13) disjoint - التحقق من عدم وجود عناصر مشتركة
        ArrayList<Integer> list1 = new ArrayList<>(
            Arrays.asList(10, 20, 30)
        );

        ArrayList<Integer> list2 = new ArrayList<>(
            Arrays.asList(40, 50, 60)
        );

        System.out.println(
            "Disjoint: " + Collections.disjoint(list1, list2)
        );

        // 14) replaceAll - استبدال قيمة محددة
        ArrayList<Integer> replaceList = new ArrayList<>(
            Arrays.asList(5, 10, 5, 20)
        );

        Collections.replaceAll(replaceList, 5, 100);
        System.out.println("ReplaceAll: " + replaceList);

        // 15) unmodifiableList - قائمة غير قابلة للتعديل
        List<Integer> readOnly =
            Collections.unmodifiableList(numbers);

        System.out.println("ReadOnly: " + readOnly);

        // readOnly.add(50);
        // UnsupportedOperationException

    }
}
