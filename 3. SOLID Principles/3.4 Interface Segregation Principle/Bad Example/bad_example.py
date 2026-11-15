from abc import ABC, abstractmethod

class Employee(ABC):
    @abstractmethod
    def eat(self):
        pass

    @abstractmethod
    def work(slef):
        pass


class Worker(Employee):
    def eat(self):
        print("Worker is Eating...")

    def work(self):
        print("Worker is working...")


class Robot(Employee):
    def work(self):
        print("Robot is working...")

    def eat(self):
        raise Exception("Robot can't eat")