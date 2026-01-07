n=int(input("Enter"))
i=1
sum=0
while(i<n):
    if n%i==0:
        sum+=i
    i =i+1   
print(sum)   