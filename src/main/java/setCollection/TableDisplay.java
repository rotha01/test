package setCollection;

import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.CellStyle;
import org.nocrala.tools.texttablefmt.Table;
import java.util.Set;

public class TableDisplay {
    public class TableView {
        public static void display(Set<Products> products){
            Table table =new Table(5,
                    BorderStyle.UNICODE_BOX_DOUBLE_BORDER);
            String[] columnName = {"ID","UUID","NAME","PRICE","EXPIRE_DATE"};
            for(String col: columnName){
                table.addCell(col, new CellStyle(CellStyle.HorizontalAlign.center));
            }
            // set width for column
            for(int i=0;i<columnName.length;i++){
                table.setColumnWidth(i,10,30);
            }
            // add data for each row
            for(Products product: products){
                table.addCell(product.getId().toString(),new CellStyle(CellStyle.HorizontalAlign.center));
                table.addCell(product.getUuid(),new CellStyle(CellStyle.HorizontalAlign.center));
                table.addCell(product.getName(),new CellStyle(CellStyle.HorizontalAlign.center));
                table.addCell(product.getPrice().toString(),new CellStyle(CellStyle.HorizontalAlign.center));
                table.addCell(product.getExpiredDate().toString(),new CellStyle(CellStyle.HorizontalAlign.center));
            }
            //
            System.out.println(table.render());
        }
    }

}
