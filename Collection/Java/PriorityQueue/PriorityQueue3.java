
public class PriorityQueue3 {
    
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
    
    
// =====================================
// 1. naturalOrder()
// ترتيب تصاعدي
// =====================================
Comparator<Integer> c1 = Comparator.naturalOrder();
// 10, 20, 30, 40


// =====================================
// 2. reverseOrder()
// ترتيب تنازلي
// =====================================
Comparator<Integer> c2 = Comparator.reverseOrder();
// 40, 30, 20, 10


// =====================================
// 3. comparing()
// المقارنة حسب خاصية مثل الاسم
// =====================================
Comparator<Student> c3 =
    Comparator.comparing(s -> s.name);


// =====================================
// 4. comparingInt()
// المقارنة حسب int
// =====================================
Comparator<Student> c4 =
    Comparator.comparingInt(s -> s.grade);


// =====================================
// 5. comparingDouble()
// المقارنة حسب double
// =====================================
Comparator<Product> c5 =
    Comparator.comparingDouble(p -> p.price);


// =====================================
// 6. reversed()
// عكس الترتيب
// =====================================
Comparator<Student> c6 =
    Comparator.comparingInt((Student s) -> s.grade)
              .reversed();


// =====================================
// 7. thenComparing()
// معيار ثانٍ للمقارنة
// =====================================
Comparator<Student> c7 =
    Comparator.comparingInt((Student s) -> s.grade)
              .thenComparing(s -> s.name);


// =====================================
// 8. thenComparingInt()
// معيار ثانٍ من نوع int
// =====================================
Comparator<Student> c8 =
    Comparator.comparingInt((Student s) -> s.grade)
              .thenComparingInt(s -> s.age);


// =====================================
// 9. thenComparingDouble()
// معيار ثانٍ من نوع double
// =====================================
Comparator<Product> c9 =
    Comparator.comparingDouble((Product p) -> p.price)
              .thenComparingDouble(p -> p.rating);


// =====================================
// 10. nullsFirst()
// وضع null في البداية
// =====================================
Comparator<String> c10 =
    Comparator.nullsFirst(Comparator.naturalOrder());


// =====================================
// 11. nullsLast()
// وضع null في النهاية
// =====================================
Comparator<String> c11 =
    Comparator.nullsLast(Comparator.naturalOrder());


// =====================================
// 12. comparingLong()
// المقارنة حسب long
// =====================================
Comparator<Employee> c12 =
    Comparator.comparingLong(e -> e.id);


// =====================================
// 13. thenComparingLong()
// معيار ثانٍ من نوع long
// =====================================
Comparator<Employee> c13 =
    Comparator.comparingInt((Employee e) -> e.age)
              .thenComparingLong(e -> e.id);

}