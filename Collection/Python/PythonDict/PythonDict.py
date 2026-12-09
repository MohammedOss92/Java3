
# ==========================================
# 1. إنشاء Dictionary فارغ وإضافة البيانات
# ==========================================

students = {}

# إضافة الطلاب باستخدام Key و Value
students[1001] = "Omar"
students[1002] = "Ali"
students[1003] = "Ahmad"

# طباعة Dictionary
print("Students:", students)


# ==========================================
# 2. جلب قيمة باستخدام Key
# ==========================================

# جلب اسم الطالب صاحب المفتاح 1002
print("Student 1002:", students[1002])

# جلب اسم الطالب صاحب المفتاح 1003
print("Student 1003:", students[1003])


# ==========================================
# 3. تعديل قيمة موجودة
# ==========================================

# تعديل اسم الطالب من Ali إلى Khaled
students[1002] = "Khaled"

# تعديل اسم الطالب من Omar إلى Mohammad
students[1001] = "Mohammad"

# طباعة Dictionary بعد التعديل
print("After modification:", students)


# ==========================================
# 4. معرفة عدد العناصر باستخدام len()
# ==========================================

# حساب عدد أزواج Key و Value
print("Size:", len(students))


# ==========================================
# 5. البحث باستخدام in
# ==========================================

# البحث عن Key
print(1001 in students)  # True
print(1005 in students)  # False

# البحث عن Value
print("Khaled" in students.values())  # True
print("Ali" in students.values())     # False

# البحث عن Key باستخدام keys()
print(1001 in students.keys())  # True


# ==========================================
# 6. حذف عنصر باستخدام pop()
# ==========================================

# حذف الطالب صاحب المفتاح 1002
# وإرجاع القيمة المحذوفة
deleted = students.pop(1002)

print("Deleted student:", deleted)

# طباعة Dictionary بعد الحذف
print("After pop:", students)

# حذف مفتاح غير موجود مع تحديد قيمة افتراضية
# لن يحدث خطأ إذا لم يكن المفتاح موجودًا
deleted = students.pop(1005, "Not Found")

print("Missing key:", deleted)


# ==========================================
# 7. حذف عنصر باستخدام del
# ==========================================

# حذف الطالب صاحب المفتاح 1003
# لا ترجع del القيمة المحذوفة
del students[1003]

print("After del:", students)


# ==========================================
# 8. عرض Keys و Values و Items
# ==========================================

# عرض جميع المفاتيح
print("Keys:", students.keys())

# عرض جميع القيم
print("Values:", students.values())

# عرض المفاتيح والقيم معًا
print("Items:", students.items())


# ==========================================
# 9. المرور على Dictionary باستخدام for
# ==========================================

# المرور على المفاتيح والقيم معًا
for student_id, name in students.items():

    print(student_id, name)


# المرور على القيم فقط
for name in students.values():

    print(name)


# المرور على المفاتيح فقط
for student_id in students.keys():

    print(student_id)


# ==========================================
# 10. جلب قيمة باستخدام get()
# ==========================================

# جلب قيمة مفتاح موجود
print(students.get(1001))

# جلب مفتاح غير موجود
# سترجع None بدلًا من KeyError
print(students.get(1005))

# تحديد قيمة افتراضية عند عدم وجود المفتاح
print(students.get(1005, "Unknown"))


# ==========================================
# 11. استخدام setdefault()
# ==========================================

# المفتاح موجود، لذلك لن تتغير قيمته
students.setdefault(1001, "Khaled")

# المفتاح غير موجود، لذلك ستتم إضافته
students.setdefault(1004, "Omar")

print("After setdefault:", students)


# ==========================================
# 12. إضافة عدة عناصر باستخدام update()
# ==========================================

# إضافة عدة أزواج دفعة واحدة
students.update({
    1005: "Ahmad",
    1006: "Ali"
})

# إذا كان المفتاح موجودًا، يتم استبدال قيمته
students.update({
    1001: "Khaled"
})

print("After update:", students)


# ==========================================
# 13. حذف جميع العناصر باستخدام clear()
# ==========================================

# حذف جميع العناصر من Dictionary
# students.clear()

# طباعة Dictionary بعد الحذف
# print("After clear:", students)


# ==========================================
# 14. إنشاء نسخة باستخدام copy()
# ==========================================

# إنشاء Dictionary جديدة مستقلة
new_students = students.copy()

# تعديل النسخة دون التأثير على الأصل
new_students[1001] = "New Name"

print("Original:", students)
print("Copy:", new_students)


# ==========================================
# 15. إنشاء Dictionary باستخدام fromkeys()
# ==========================================

# قائمة المفاتيح
keys = [2001, 2002, 2003]

# إنشاء Dictionary وإعطاء كل مفتاح قيمة ابتدائية
new_data = dict.fromkeys(keys, "Unknown")

print("Fromkeys:", new_data)


# ==========================================
# 16. حذف آخر عنصر باستخدام popitem()
# ==========================================

# حذف آخر زوج تمت إضافته وإرجاعه
deleted_item = students.popitem()

print("Deleted item:", deleted_item)

# طباعة Dictionary بعد الحذف
print("After popitem:", students)


# ==========================================
# 17. التحقق من حالة Dictionary
# ==========================================

# التحقق هل Dictionary فارغة
print("Is empty:", len(students) == 0)




# =================================
# Python Dictionary (dict)
# Time Complexity
# =================================

# إضافة أو تعديل عنصر
students[key] = value          # O(1) Average

# جلب قيمة باستخدام المفتاح
students[key]                  # O(1) Average
students.get(key)              # O(1) Average
students.get(key, default)     # O(1) Average

# إضافة إذا لم يكن المفتاح موجودًا
students.setdefault(key, value) # O(1) Average

# البحث عن مفتاح
key in students                # O(1) Average

# البحث عن قيمة
value in students.values()     # O(n)

# حذف عنصر باستخدام المفتاح
students.pop(key)              # O(1) Average
del students[key]              # O(1) Average

# حذف آخر زوج تمت إضافته
students.popitem()             # O(1) Average

# عدد العناصر
len(students)                  # O(1)

# عرض المفاتيح والقيم والأزواج
students.keys()                # O(1) لإنشاء View
students.values()              # O(1) لإنشاء View
students.items()               # O(1) لإنشاء View

# المرور على جميع العناصر
for key, value in students.items():
    pass                       # O(n)

# إضافة أو تحديث عدة عناصر
students.update(other)         # O(k) Average

# نسخ Dictionary
new_students = students.copy() # O(n)

# حذف جميع العناصر
students.clear()               # O(n)

# =================================
# Space Complexity
# =================================

# Dictionary تخزن n من العناصر
# Space Complexity = O(n)

