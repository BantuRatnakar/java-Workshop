public class TypeCastingExample {
    public static void main(String[] args) {
        byte b = 120;       
        byte result = (byte)(b + 10);

        System.out.println("Original value: " + b);
        System.out.println("After adding 10 (with casting): " + result);
    }
}
