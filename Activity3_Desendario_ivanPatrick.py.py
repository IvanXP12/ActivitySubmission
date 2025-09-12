score  = int(input("Enter your score: "))

if score >= 90 and score <= 100:
    print("Grade A!")
elif score >= 80 and score <= 89:
    print("Grade B!")
    
elif score >= 70 and score <= 79:
    if score >= 75:
        print("Grade C!") 
    else:
        print("Grade D!")
else:
    print("Grade F!")        
