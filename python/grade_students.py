
number_of_passed = 0;
number_of_failed = 0;
while number_of_passed + number_of_failed < 15:
     score = int(input("Enter student score: "))
     if score < 45:
         number_of_failed+1
     else:
         number_of_passed+1
print("Number of passed student is " + number_of_passed + " and the number of failed student is " + number_of_failed )
