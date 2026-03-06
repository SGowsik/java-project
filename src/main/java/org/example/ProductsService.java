package org.example;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ProductsService {

    public List<Productcontroller> createproduct(){
        List<Productcontroller> products = new ArrayList<>();
        for (int i =1;i<=20;i++){
            products.add(new Productcontroller(i,"productname",i*100));
        }
        return products;
    }
  public void saveproducts (List<Productcontroller> productcontrollers) throws Exception{
      ObjectOutputStream objectOutputStream =
              new ObjectOutputStream(new FileOutputStream("Product.ser"));
      objectOutputStream.writeObject(productcontrollers);
      objectOutputStream.close();

  }
  public List<Productcontroller> readproducts() throws  Exception{
      ObjectInputStream objectInputStream =
              new ObjectInputStream(new FileInputStream("Product.ser") {
              });
                  List<Productcontroller> products = (List<Productcontroller>)objectInputStream.readObject();
      objectInputStream.close();
      return products;

  }
 }
