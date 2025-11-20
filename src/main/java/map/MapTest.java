package map;

public class MapTest {

    public static void main(String[] args) {
        Map ht = new HashTableNaive();
        ht.put("Oak",10);
        ht.put("Pine",30);
        ht.put("Coconut Tree",20);
        System.out.println(ht.get("Oak")); // 20
        System.out.println(ht.get("Pine")); // 30
        System.out.println(ht.get("Coconut Tree"));
    }
}
