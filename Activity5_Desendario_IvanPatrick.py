def celsius_to_farenheit(celsius,fahrenheit):
    return celsius * 1.8 + 32
c = float(input("Enter celsius: "))

def km_to_miles(kilomemters,miles):
    return kilomemters * 0.621371

k = float(input("Enter kilometer: "))

print(f"{k} is {c*0.621371} miles")
print(f"{c} is {c*1.8+32} fahrenheit")

