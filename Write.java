import java.io.FileWriter;
import java.io.BufferedWriter;
public class Write {
    public static void main(String[] args) {
        String fileName = "myNewFile1.txt";
        String storyPart1 = "The tale concerns a shepherd boy who repeatedly fools the people into believing a wolf is attacking his town's flock.";
        String storyPart2 = "When an actual wolf appears, and the boy calls for help, the villagers believe that it is another false alarm, and the sheep are eaten by the wolf.";
        try(FileWriter fileWriter = new FileWriter(fileName);
            BufferedWriter writer = new BufferedWriter(fileWriter);){
                writer.write(storyPart1);
                writer.newLine(); 
                writer.write(storyPart2);
                System.out.println("Buffered story written to '" + fileName + "' successfully.");
            } catch (Exception e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
    }
}
