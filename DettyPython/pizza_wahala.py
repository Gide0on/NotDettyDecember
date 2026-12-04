
print("\nPizza Type\tSlices\tPrice")
print("Sapa Size\t4\t2500")
print("Small Money\t6\t2900")
print("Big Boys\t8\t4000")
print("Odogwu\t\t12\t5200")


number_of_people = int(input("\nEnter number of people: "))
pizza_type = input("Enter pizza type: ").lower()


pizza_menu = {
    "sapa size": (4, 2500),
    "small money": (6, 2900),
    "big boys": (8, 4000),
    "odogwu": (12, 5200)
}


if pizza_type in pizza_menu and number_of_people > 0:

    slices_per_box, price_per_box = pizza_menu[pizza_type]


    boxes = (number_of_people + slices_per_box - 1) // slices_per_box


    leftover_slices = (boxes * slices_per_box) - number_of_people


    total_price = boxes * price_per_box


    print("\n----- ORDER SUMMARY -----")
    print("Pizza type:", pizza_type)
    print("Number of boxes to buy:", boxes, "boxes")
    print("Number of leftover slices:", leftover_slices)
    print("Total price: ₦", total_price)

else:
    print("Invalid pizza type or number of people.")
