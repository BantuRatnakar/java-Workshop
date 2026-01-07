import java.util.Deque;
import java.util.LinkedList;
public class LinkedQueueEx{
    public static void main(String[] args) {
        Deque <Integer>num=new LinkedList<>();
        num.offerFirst(2);
        num.offerLast(98);
        num.offerFirst(9);
        num.offerLast(5);
        num.offer(1);
        num.offer(null);
        num.offer(1);
        System.out.println("Queue:");
        System.out.println("PeekFirst:"+num.peekFirst());
        System.out.println("PeekLast:"+num.peekLast());

    }
}


