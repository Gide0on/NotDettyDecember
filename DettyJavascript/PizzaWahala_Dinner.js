const prompt = require("prompt-sync")
function calculateWage(deliveries) {

    let amountPerParcel;
    let basePay = 5000;


    if (deliveries < 50) {
        amountPerParcel = 160;
    }
    else if (deliveries >= 50 && deliveries <= 59) {
        amountPerParcel = 200;
    }
    else if (deliveries >= 60 && deliveries <= 69) {
        amountPerParcel = 250;
    }
    else {
        amountPerParcel = 500;
    }

    let wage = (deliveries * amountPerParcel) + basePay;

    return wage;
}


let deliveries = Number(
    prompt("Enter number of successful deliveries:")
);


if (!Number.isInteger(deliveries) ||
    deliveries < 0 || deliveries > 100) {

    alert("Invalid number of deliveries. Enter a number between 0 and 100.");

} else {

    let result = calculateWage(deliveries);


    console.log("Rider's total wage is: N" + result);
    alert("Rider's total wage is: N" + result);
}
