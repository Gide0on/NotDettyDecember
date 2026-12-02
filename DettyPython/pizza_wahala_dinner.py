def calculate_wage(deliveries):

    base_pay = 5000

    if deliveries < 50:
        amount_per_parcel = 160

    elif deliveries >= 50 and deliveries <= 59:
        amount_per_parcel = 200

    elif deliveries >= 60 and deliveries <= 69:
        amount_per_parcel = 250

    else:
        amount_per_parcel = 500


    wage = (deliveries * amount_per_parcel) + base_pay

    return wage


deliveries = int(input("Enter number of successful deliveries: "))


if deliveries < 0 or deliveries > 100:
    print("Invalid number of deliveries. Enter a number between 0 and 100.")

else:

    result = calculate_wage(deliveries)


    print("Rider's total wage is: N", result)
