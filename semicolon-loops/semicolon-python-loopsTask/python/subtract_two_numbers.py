

def subtract_two_numbers(first_number, second_number) :

    difference = first_number - second_number

    if(first_number < second_number):

        difference = second_number - first_number

    else :

        difference = first_number - second_number

    return difference


def divide_two_numbers(first_number, second_number) :

    quotient = first_number / second_number

    return quotient


def exponent_two_numbers(first_number, second_number) :

    result = first_number**second_number

    return result





print(subtract_two_numbers(50, 90))
print(divide_two_numbers(50, 90))
print(exponent_two_numbers(2, 8))

