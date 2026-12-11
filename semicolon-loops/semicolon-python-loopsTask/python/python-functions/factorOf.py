
def factorsOf(userInteger) :

    count = 0

    for numbers in range(1, userInteger+1):
    
        if userInteger % numbers == 0 :
            count += 1

    return count



print(factorsOf(10))
