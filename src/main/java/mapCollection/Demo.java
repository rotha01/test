package mapCollection;


import java.util.HashMap;
import java.util.Map;

public class Demo {
    public static void main(String[] args) {

        //HashMap
        Map<Integer, String> names = new HashMap<>();
        // add element
        names.put(3,"jame");
        names.put(1,"koko");
        names.put(2,"jame");
        // remove
        names.remove(1);
        names.remove(2, "jame");
        // update
        // (key, newValue)
        names.replace(3,"los");
        // for each
        for(Map.Entry<Integer, String> element: names.entrySet()){
            System.out.println(element);
        }
        // print
        System.out.println(names);

    }
}
