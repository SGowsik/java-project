package org.example;

import java.util.List;
import com.fasterxml.jackson.databind.ObjectMapper;


/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) throws Exception {
       ProductsService service = new ProductsService();
       List<Productcontroller> product = service.createproduct();
       service.saveproducts(product);
        List<Productcontroller> loadedProducts = service.readproducts();

        ObjectMapper objectMapper = new ObjectMapper();
         String json = objectMapper.writerWithDefaultPrettyPrinter()
                 .writeValueAsString(loadedProducts);
        System.out.println(json);

        /*for(Productcontroller p : loadedProducts)
        { System.out.println(p.getName() + " - " + p.getPrice());
        }*/
    }
}
