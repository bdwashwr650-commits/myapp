package com.devabdo.myapp

import json
import os
from datetime import datetime

class TaskManager:
    def __init__(self, filename="tasks.json"):
        self.filename = filename
        self.tasks = self.load_tasks()

    def load_tasks(self):
        """تحميل المهام من الملف إن كان موجود"""
        if os.path.exists(self.filename):
            try:
                with open(self.filename, 'r', encoding='utf-8') as f:
                    return json.load(f)
            except (json.JSONDecodeError, IOError):
                return []
        return []

    def save_tasks(self):
        """حفظ المهام في الملف"""
        with open(self.filename, 'w', encoding='utf-8') as f:
            json.dump(self.tasks, f, ensure_ascii=False, indent=2)

    def add_task(self, title, priority="normal"):
        """إضافة مهمة جديدة"""
        task = {
            "id": len(self.tasks) + 1 if self.tasks else 1,
            "title": title,
            "priority": priority, # low, normal, high
            "completed": False,
            "created_at": datetime.now().strftime("%Y-%m-%d %H:%M:%S")
        }
        # ضمان فريدية الـ ID
        max_id = max([t['id'] for t in self.tasks], default=0)
        task["id"] = max_id + 1
        
        self.tasks.append(task)
        self.save_tasks()
        print(f"✅ تمت إضافة المهمة: '{title}' (الأولوية: {priority})")

    def view_tasks(self):
        """عرض جميع المهام"""
        print("\n" + "="*40)
        print(f"{'ID':<4} | {'المهمة':<15} | {'الأولوية':<10} | 'الحالة':<10}")
        print("-" * 40)
        
        if not self.tasks:
            print("لا توجد مهام بعد. أضف مهمة جديدة!")
            return

        for task in self.tasks:
            status = "✅ مكتمل" if task["completed"] else "❌ مقبل"
            first_char = task['title'][0].upper() if task['title'] else '?'
            print(f"{task['id']:<4} | {task['title']:<15} | {task['priority']:<10} | {status:<10}")
        
        print("=" * 40)

    def complete_task(self, task_id):
        """تحديد مهمة كمكتملة"""
        for task in self.tasks:
            if task['id'] == task_id:
                task['completed'] = True
                self.save_tasks()
                print(f"🎉 تم إكمال المهمة: '{task['title']}'")
                return
        print(f"⚠️  لم يتم العثور على مهمة برقم ID: {task_id}")

    def delete_task(self, task_id):
        """حذف مهمة"""
        for i, task in enumerate(self.tasks):
            if task['id'] == task_id:
                deleted_task = self.tasks.pop(i)
                # إعادة ضبط الـ IDs للحفاظ على الترتيب
                for idx, t in enumerate(self.tasks):
                    t['id'] = idx + 1
                self.save_tasks()
                print(f"🗑️ تم حذف المهمة: '{deleted_task['title']}'")
                return
        print(f"⚠️  لم يتم العثور على مهمة برقم ID: {task_id}")

    def stats(self):
        """عرض إحصائيات بسيطة"""
        total = len(self.tasks)
        completed = sum(1 for t in self.tasks if t['completed'])
        pending = total - completed
        print(f"\n📊 الإحصائيات: الإجمالي: {total} | المكتمل: {completed} | المتبقي: {pending}\n")


def main():
    manager = TaskManager()
    
    print("\n🚀 نظام إدارة المهام - أهلاً وسهلاً!")
    print("الأوامر:")
    print("  1. إضافة مهمة")
    print("  2. عرض المهام")
    print("  3. إكمال مهمة")
    print("  4. حذف مهمة")
    print("  5. إحصائيات")
    print("  0. خروج\n")

    while True:
        choice = input("اختر رقم العملية: ").strip()

        if choice == '1':
            title = input("أدخل عنوان المهمة: ").strip()
            if title:
                priority = input("أدخل الأولوية (low/normal/high) [normal]: ").strip().lower() or "normal"
                manager.add_task(title, priority)
            else:
                print("⚠️  لا يمكن إضافة مهمة بدون عنوان.")

        elif choice == '2':
            manager.view_tasks()

        elif choice == '3':
            try:
                task_id = int(input("أدخل رقم ID المهمة لإكمالها: "))
                manager.complete_task(task_id)
            except ValueError:
                print("⚠️  الرجاء إدخال رقم صحيح.")

        elif choice == '4':
            try:
                task_id = int(input("أدخل رقم ID المهمة لحذفها: "))
                manager.delete_task(task_id)
            except ValueError:
                print("⚠️  الرجاء إدخال رقم صحيح.")

        elif choice == '5':
            manager.stats()

        elif choice == '0':
            print("👋 وداعاً! تم حفظ المهام.")
            break

        else:
            print("⚠️  اختيار غير صحيح. حاول مرة أخرى.")


if __name__ == "__main__":
    main()
