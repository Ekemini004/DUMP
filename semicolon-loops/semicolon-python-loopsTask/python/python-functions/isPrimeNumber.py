
def isPrimeNumber(usersNumber):

    count = 0

    for number in range (1, usersNumber+1) :

        if usersNumber % number == 0 :
       
            count += 1


    if count > 2 :

        isPrimeNumber = False
        
    else : 
        isPrimeNumber = True


    return isPrimeNumber




print(isPrimeNumber(7))

