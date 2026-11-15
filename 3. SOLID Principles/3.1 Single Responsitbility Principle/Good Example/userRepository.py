from user import User

class UserRepository:
    def __init__(self, db , user : "User" , password):
        self.db = db
        self.user = user
        self.password = password

    def save_to_database(self):
        print(f"Saving user {self.user.name} to the database...")
    
    def delete_user_from_database(self):
        print(f"Deleting user {self.user.naUserme} from the database...")