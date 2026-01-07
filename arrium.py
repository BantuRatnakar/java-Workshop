num= int(input("enter:"))
if num==0:
    print("It is not a prime")
else:   
  i=1
  cnt=0
  while(i<=num):
    if num%i==0:
       cnt=cnt+1 
    i=i+1  
  if cnt==2:
    print("It is prime")
  else:
    print("It is not a prime")
    
    


           



            

