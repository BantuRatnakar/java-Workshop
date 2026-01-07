num=int(input("Enter num :"))
for i in range(1,num+1):
    for j in range(1,num+1):
        if j==0 or j==num+1:
           print("*",end="")
        else:
            if(i==j):
                print("*")   