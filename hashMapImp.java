import java.util.*;

public class hashMapImp {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Apple", 280);
        map.put("banana", 60);
        map.put("mango", 400);

        map.put("Apple", 220);
        System.out.println(map.get("banana"));
        System.out.println(map.containsKey("Apple"));
        map.remove("Apple");
        System.out.println(map);
        for (String f : map.keySet()) {
            System.out.println(f + " " + map.get(f));
            System.out.println("After:" + map.getOrDefault("orange", 200));
        }
    }

}
