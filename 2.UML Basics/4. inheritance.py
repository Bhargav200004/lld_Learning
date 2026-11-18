class Animal:
    def __init__(self, name: str, age: int) -> None:
        self.__name = name
        self.__age = age

    def get_name(self) -> str:
        return self.__name

    def get_age(self) -> int:
        return self.__age

    def eat(self) -> None:
        print(f"{self.__name} is eating.")

    def sleep(self) -> None:
        print(f"{self.__name} is sleeping.")


class Dog(Animal):
    def __init__(self, name: str, age: int, breed: str) -> None:
        super().__init__(name, age)
        self.__breed = breed

    def get_breed(self) -> str:
        return self.__breed

    def bark(self) -> None:
        print(f"{self.get_name()} is barking.") 




animal = Animal("Generic Animal", 5)
dog = Dog("Buddy", 3, "Golden Retriever")

animal.eat()
animal.sleep()

dog.eat()
dog.sleep()
dog.bark()
print(f"{dog.get_name()} is a {dog.get_breed()} and is {dog.get_age()} years old.")



    