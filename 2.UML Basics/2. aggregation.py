class Student:
    def __init__(self, name: str, roll_no: int) -> None:
        self.__name: str = name
        self.__roll_no: int = roll_no

    def get_name(self) -> str:
        return self.__name

    def get_roll_no(self) -> int:
        return self.__roll_no


class Department:
    def __init__(self, name: str) -> None:
        self.__name: str = name
        self.__students: list[Student] = []

    def add_student(self, student: Student) -> None:
        self.__students.append(student)

    def show_students(self) -> None:
        print(f"\nDepartment: {self.__name}")
        print("Students:")
        for student in self.__students:
            print(f"Name: {student.get_name()}, Roll No: {student.get_roll_no()}")


student1: Student = Student("Rahul", 101)
student2: Student = Student("Priya", 102)
student3: Student = Student("Amit", 103)


cs_department: Department = Department("Computer Science")

cs_department.add_student(student1)
cs_department.add_student(student2)
cs_department.add_student(student3)


cs_department.show_students()