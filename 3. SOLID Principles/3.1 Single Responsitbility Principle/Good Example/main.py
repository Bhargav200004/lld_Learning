from user import User
from userRepository import UserRepository

user = User("John Doe", 25, "john@example.com")
user_repo = UserRepository("mydb", user, "mypassword")

user.get_user_info()
user_repo.save_to_database()