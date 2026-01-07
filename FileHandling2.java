import java.io.FileReader;
public class FileHandling2 {
    public static void main(String args[]){
     String fileName="Cubiod.java";
     StringBuilder content= new StringBuilder();
     try(FileReader reader=new FileReader(fileName)){
        int character;
        while((character=reader.read())!=-1){
            content.append((char) character);
        }
        System.out.println("Content"+fileName+":");
        System.out.println(content.toString());
     }catch(Exception e){
        System.out.println("Error reading from file"+e);
     }
    }    
}
