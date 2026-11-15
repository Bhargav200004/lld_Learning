class User:
    def __init__(self,name,age,email):
        self.name = name
        self.age = age
        self.email = email

    def get_user_info(self):
        print(f"Name: {self.name}, Age: {self.age}, Email: {self.email}")

    def is_adult(self) -> bool:
        return self.age >= 18

    def save_to_database(self):
        print(f"Saving user {self.name} to the database...")

    def delete_user_from_database(self):
        print(f"Deleting user {self.name} from the database...")