nums = set()
nums.add(50)
nums.add(20)
nums.add(40)
nums.add(10)
nums.add(20)
print (nums)
print(len(nums))

#search
print(20 in nums)  # True
print(30 in nums)  # False

print(50 in nums)
#للحظف لكن تعطي خطا اذا لم يكن موجود
nums.remove(20)
print(nums)
#تحذف العنصر إذا كان موجودًا، ولا تعطي خطأ إذا لم يكن موجودًا.
nums.discard(30)
print(nums)
#تحذف عنصرًا عشوائيًا من المجموعة وترجعه.
#انتبه: pop() في Python set لا تقبل index، ولا تضمن حذف أصغر أو أكبر عنصر.
nums1 = {10, 20, 30, 40}

x = nums1.pop()

print(x)    # العنصر الذي حُذف
print(nums1) # 


#update()
#
#تضيف عدة عناصر دفعة واحدة إلى المجموعة
#
nums1 = {10, 20, 30}
nums2 = {30, 40, 50}

nums1.update(nums2)

print(nums1) # {10, 20, 30, 40, 50}

###
#العملية الرمز المعنى
#Union A \| B جميع العناصر دون تكرار
#Intersection A & B العناصر المشتركة
#Difference A - B عناصر A غير الموجودة في B
#Symmetric Difference A ^ B العناصر غير المشتركة بينهما
###
A = {10, 20, 30, 40}
B = {30, 40, 50, 60}
print(A | B)
print(A & B)
print(A - B)
print(B - A)
print(A ^ B)


#issubset() هل كل عناصر المجموعة موجودة في المجموعة الأخرى؟
#issuperset() هل المجموعة تحتوي على جميع عناصر المجموعة الأخرى؟

Aa = {10, 20, 30, 40}
Bb = {10, 20}

print(Bb.issubset(Aa))   # True
print(Aa.issuperset(Bb)) # True
print(A.issubset(B))


A = {10, 20, 30}

B = A.copy()

B.add(40)

print(A) # {10, 20, 30}
print(B) # {10, 20, 30, 40}
B.discard(20)
print (A)

A = {10, 20, 30}

A.clear()

print(A)      # set()
print(len(A)) # 0

