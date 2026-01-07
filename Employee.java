public class Employee{
   String name;
   int bs;
   int Hra;
   int Dra;
   int Id;
   Employee(String name,int bs,int Hra,int Dra,int Id){
       this.name =name;
       this.bs=bs;
       this.Hra=Hra;
       this.Dra=Dra;
       this.Id=Id;
    }
    public String getName(){
        return this.name;
    }
    public void setName(String name){
        this.name=name;
    }
    public int getBs(){
        return this.bs;
    }
    public void setBs(int bs){
        this.bs=bs;
    }
    public int getHra(){
        return this.Hra;
    }
    public void setHra(int Hra){
        this.Hra=Hra;
    }
    public int getDra(){
       return this.Dra;
    }
    public void setDra(int Dra){
        this.Dra=Dra;
    }
    public int getId(){
        return this.Id;
    }
    public void setId(int Id){
        this.Id=Id;
    }
    public double calSalary(){
        double gs=this.bs+(0.1*this.Hra)+(0.2*this.Dra);
        return gs;
    }
    public void details(){
        System.out.println("name"+name);
        System.out.println("id"+Id);
        System.out.println("bs"+bs);
        System.out.println("hra"+Hra);
        System.out.println("Dra"+Dra);
        System.out.println("Total Sal"+calSalary());

    }
}