n=3 
for i in range(1,n+1):
    print(" "*(n-i), end ="") 
    for k in range(1,i+1):
     print(k,end=" ")
    print()     
for j in range(n-1,0,-1):
    print(" "*(n-j),end ="")
    for l in range(1,j+1):
       print(l,end=" ")
    print()   
print()    