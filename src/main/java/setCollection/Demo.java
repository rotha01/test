package setCollection;

import org.nocrala.tools.texttablefmt.Table;

import javax.management.ImmutableDescriptor;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.UUID;
import setCollection.TableDisplay;
import setCollection.Products;

public class Demo {
    public static void main(String[] args) {
        Table table = new Table(5);

        Set<Products> products = new HashSet<>();
        products.add(new Products(1,
                UUID.randomUUID().toString(),
                "COCA",1.5,
                LocalDate.now()));
        products.add(new Products(2,
                UUID.randomUUID().toString()," Milk ",
                2.5,LocalDate.now()));
        products.add(new Products(3,
                UUID.randomUUID().toString()," Tea ",
                3.5,LocalDate.now()));


        System.out.println("=============== List of Products ===============");
        TableDisplay.TableView.display(products);

        System.out.print("[+] Please input id for search :");
        int id = new Scanner(System.in).nextInt();

        for (Products p : products) {
            if (p.getId().equals(id)) {
                TableDisplay.TableView.display(Set.of(p));
            }
        }
    }
}
