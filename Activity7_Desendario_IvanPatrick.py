correct_password = "123456"
attempt = " "

while attempt != correct_password:
    attempt = input("Enter the password: ")
    if attempt != correct_password:
        print("Incorrect password. Please try again.")
        
print("Correct password. Access granted.")