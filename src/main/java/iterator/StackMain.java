package iterator;

public class StackMain {
    public static void main(String[] args) {
        Stack<String> stack = new LinkedStack<String>();
        stack.push("Computer");
        stack.push("Table");
        /*
        Iterator ite = stack.iterator();
        ite.next();
        ite.next();
        stack.push("Table");
        if (ite.hasNext()) {
            System.out.println("how come you have some next !?!?");
        }*/
    }
}
