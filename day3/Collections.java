package day3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;

public class Collections {
    public static void main(String[] args) {
        ArrayList<String> name = new ArrayList<>();
        name.add("Girish");
        name.add("Kumar");
        System.out.println(name);

        LinkedList<Integer> nums=new LinkedList<>();
        nums.add(1);
        nums.add(2);
        nums.addFirst(9);
        System.out.println(nums);

        HashMap<String,Integer> map= new HashMap<>();
        map.put("Girish",1);
        map.put("Kumar",2);
        System.out.println(map);
        System.out.println(map.get("Asha"));
        System.out.println(map.containsKey("Ravi"));
        
    }
}
