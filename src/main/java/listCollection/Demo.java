package listCollection;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Demo {
    public static void main(String[] args) {
//       List<String> names = new java.util.ArrayList<>(4);
//        names.add("Dara");
//        names.add("Daniel");
//
//        names = new java.util.ArrayList<>(
//                List.of("Monika", "Baba", "Kanan")
//        );
//        //View only (immutable list)
//        List<String> newNames = List.of("Daniel", "Baba", "Kanan");
//        for(String name : names) {
//            System.out.println(name);
//        }
//        for(int i = 0; i < newNames.size(); i++) {
//            System.out.println(newNames.get(i));
//        }

        //remove
        List<String> names = new ArrayList<>(
                List.of("Jame","Hav","Kanahacha")
        );
//        names.add(3,"sopi");
        System.out.println(names);
//        // update element using index
//        names.set(0,"jonh");
        /// remove
//        names.remove("Jame");
//        names.remove(0);
//        names.removeFirst();
//        names.removeLast();

//        System.out.print("[+] Please input the name for remove : ");
//        Scanner sc = new Scanner(System.in);
//        String name = sc.nextLine();
//        // remove using condition with lambda expression
//        names.removeIf(e->e.equalsIgnoreCase(name));
//        System.out.println(names);

    }
}
