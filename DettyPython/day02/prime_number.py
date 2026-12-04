
given_number = int(input("Enter a number: "))


factor_count = 0

for divisor in range(1, given_number + 1):

    if given_number % divisor == 0:
        factor_count += 1

if factor_count == 2:
    print(given_number, "is a prime number.")
else:
    print(given_number, "is not a prime number.")



print("\nPrime numbers between 1 and", given_number, "are:")

for current_number in range(2, given_number + 1):

    current_factor_count = 0

    for divisor in range(1, current_number + 1):

        if current_number % divisor == 0:
            current_factor_count += 1

    if current_factor_count == 2:
        print(current_number, end=" ")
