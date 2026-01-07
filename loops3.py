arr=[6,2,27,34,35,67,98,99,30]
first = second =third= fourth=float("-inf")
for num in arr:
    if num>first:
        fourth = third
        third = second
        second = first
        first = num
    elif num>second and num!=first:
        fourth=third
        third = second 
        second = num
    elif num>third and num!=first and num!=second:
        fourth = third
        third = num
    elif num>fourth and num!=first and  num!=second and num!= third:
        fourth =num    
if fourth == float("-inf"):
    print("there is no third element in the array") 
else:
    print("The forth highest numer is:",fourth)                   
