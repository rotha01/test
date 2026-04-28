package setCollection;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;
import org.nocrala.tools.texttablefmt.Table;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;
import java.util.UUID;

@AllArgsConstructor
@Data
 class Products{
    private Integer id;
    private String uuid;
    private String name;
    private Double price;
    private LocalDate expiredDate;
}

