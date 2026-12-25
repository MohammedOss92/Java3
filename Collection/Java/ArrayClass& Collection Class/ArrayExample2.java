
import java.util.*;

public class ArrayExample2 {

    public static void main(String[] args) {

        // 1) إنشاء مصفوفة
        int[] numbers = {30, 10, 40, 20, 50};

        System.out.println("Original: " +
                Arrays.toString(numbers));

        // 2) sort - ترتيب تصاعدي
        Arrays.sort(numbers);

        System.out.println("Sort: " +
                Arrays.toString(numbers));

        // 3) binarySearch - البحث عن عنصر
        int index = Arrays.binarySearch(numbers, 30);

        System.out.println("Binary Search: " + index);

        // 4) toString - تحويل المصفوفة إلى String
        String result = Arrays.toString(numbers);

        System.out.println("ToString: " + result);

        // 5) equals - مقارنة مصفوفتين
        int[] a = {10, 20, 30};
        int[] b = {10, 20, 30};

        System.out.println("Equals: " +
                Arrays.equals(a, b));

        // 6) fill - ملء المصفوفة بقيمة واحدة
        int[] filled = {1, 2, 3, 4};

        Arrays.fill(filled, 7);

        System.out.println("Fill: " +
                Arrays.toString(filled));

        // 7) copyOf - نسخ المصفوفة بحجم جديد
        int[] copied = Arrays.copyOf(numbers, 7);

        System.out.println("CopyOf: " +
                Arrays.toString(copied));

        // 8) copyOfRange - نسخ جزء من المصفوفة
        int[] range = Arrays.copyOfRange(numbers, 1, 4);

        System.out.println("CopyOfRange: " +
                Arrays.toString(range));

        // 9) asList - تحويل العناصر إلى List
        List<Integer> list =
                Arrays.asList(10, 20, 30);

        System.out.println("AsList: " + list);

        // 10) deepToString - طباعة 2D Array
        int[][] matrix = {
            {10, 20},
            {30, 40}
        };

        System.out.println("DeepToString: " +
                Arrays.deepToString(matrix));

        // 11) deepEquals - مقارنة مصفوفتين متعددتي الأبعاد
        int[][] matrix2 = {
            {10, 20},
            {30, 40}
        };

        System.out.println("DeepEquals: " +
                Arrays.deepEquals(matrix, matrix2));

        // 12) stream - حساب المجموع
        int sum = Arrays.stream(numbers).sum();

        System.out.println("Sum: " + sum);

        // حساب عدد العناصر
        long count = Arrays.stream(numbers).count();

        System.out.println("Count: " + count);

        // حساب المتوسط
        double average = Arrays.stream(numbers).average().orElse(0);

        System.out.println("Average: " + average);

        // filter - اختيار العناصر الأكبر من 20
        int[] filtered = Arrays.stream(numbers)
                .filter(n -> n > 20)
                .toArray();

        System.out.println("Filter: " +
                Arrays.toString(filtered));
    }
}
