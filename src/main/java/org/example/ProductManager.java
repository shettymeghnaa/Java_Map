package org.example;

import java.util.*;

public class ProductManager {
    HashMap<Integer,Product> products= new HashMap<>();

    public void add(Product product){
        products.put(product.getProductId(),product);
    }

     public void sortByPriceAsc() {
         List<Product> sortedList = new ArrayList<>(products.values());
         sortedList.sort(Comparator.comparingDouble(Product::getPrice));
         for (Product product : sortedList) {
             System.out.println(product.getProductName() + " - " + product.getPrice());
         }
     }
     public void sortByPriceDesc() {
         List<Product> sortedList = new ArrayList<>(products.values());
         sortedList.sort(Comparator.comparingDouble(Product::getPrice).reversed());
         for (Product product : sortedList) {
             System.out.println(product.getProductName() + " - " + product.getPrice());
         }
     }
    public void sortByDiscountAsc() {
        List<Product> sortedList = new ArrayList<>(products.values());
        sortedList.sort(Comparator.comparingInt(Product::getDiscountPercentage));
        for (Product product : sortedList) {
            System.out.println(product.getProductName() + " - " + product.getPrice());
        }
    }
    public void sortByDiscountDesc() {
        List<Product> sortedList = new ArrayList<>(products.values());
        sortedList.sort(Comparator.comparingInt(Product::getDiscountPercentage).reversed());
        for (Product product : sortedList) {
            System.out.println(product.getProductName() + " - " + product.getPrice());
        }
    }
    public void sortByRating(){
         List<Product> sortedList = new ArrayList<>(products.values());
         sortedList.sort(Comparator.comparingInt(Product::getRating));
         for(Product product : sortedList) {
             System.out.println(product.getProductName() + " - " + product.getRating());
         }
    }

    public void filterByName(String name){
         Iterator<Product> iterator = products.values().iterator();
            while(iterator.hasNext()){
                Product product = iterator.next();
                if(!product.getProductName().equalsIgnoreCase(name))
                    iterator.remove();
            }
            for(Product product : products.values())
                System.out.println(product.getProductName()+" - "+product.getBrand());
    }

    public void filterByBrand(String brand){
        Iterator<Product> iterator = products.values().iterator();
        while(iterator.hasNext()){
            Product product = iterator.next();
            if(!product.getBrand().equalsIgnoreCase(brand))
                iterator.remove();
        }
        for(Product product : products.values())
            System.out.println(product.getProductName()+" - "+product.getBrand());
    }

    public void filterByCategory(String category){
        Iterator<Product> iterator = products.values().iterator();
        while(iterator.hasNext()){
            Product product = iterator.next();
            if(!product.getCategory().equalsIgnoreCase(category))
                iterator.remove();
        }
        for(Product product : products.values())
            System.out.println(product.getProductName()+" - "+product.getBrand()+ " - "+product.getCategory());
    }

    public void filterByRange(double min, double max){
         List<Product> filtered = new ArrayList<>(products.values());
         for(Product product : filtered){
             if((product.getPrice()<min) || (product.getPrice()>max)){
                 filtered.remove(product);
             }

         }
        for(Product product : filtered)
            System.out.println(product.getProductName()+" - "+product.getPrice());
    }
}
