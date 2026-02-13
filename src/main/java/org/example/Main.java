package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ProductManager manager = new ProductManager();
            manager.add(new Product(1,"iPhone 13",999.99,"Apple","Smartphone",4,10));
            manager.add(new Product(2,"Galaxy S21",799.99,"Samsung","Smartphone",4,15));
            manager.add(new Product(3,"Pixel 6",599.99,"Google","Smartphone",4,20));
            manager.add(new Product(4,"MacBook Pro",1999.99,"Apple","Laptop",5,5));
            manager.add(new Product(5,"Surface Laptop",1499.99,"Microsoft","Laptop",4,10));

        System.out.println("operation 1: Sort By Price Ascending");
        System.out.println("operation 2: Sort By Price Descending");
        System.out.println("operation 3: Sort By Discount Ascending");
        System.out.println("operation 4: Sort By Discount Descending");
        System.out.println("operation 5: Sort By Rating");
        System.out.println("operation 6: Filter By Name");
        System.out.println("operation 7: Filter By Brand");
        System.out.println("operation 8: Filter By Category");
        System.out.println("operation 9: Filter By Range");

        System.out.println("Enter your choice: ");
        Scanner sc = new Scanner(System.in);
        int option = sc.nextInt();

        switch(option){
            case 1: manager.sortByPriceAsc();
            break;
            case 2: manager.sortByPriceDesc();
            break;
            case 3: manager.sortByDiscountAsc();
            break;
            case 4: manager.sortByDiscountDesc();
            break;
            case 5: manager.sortByRating();
            break;
            case 6:
                System.out.println("Enter the name to filter");
                String name = sc.next();
                manager.filterByName(name);
                break;
            case 7:
                System.out.println("Enter the brand to filter");
                String brand = sc.next();
                manager.filterByBrand(brand);
                break;
            case 8:
                System.out.println("Enter the category to filter");
                String category = sc.next();
                manager.filterByCategory(category);
                break;
            case 9:
                System.out.println("Enter the minimum price");
                double minPrice = sc.nextDouble();
                System.out.println("Enter the maximum price");
                double maxPrice = sc.nextDouble();
                manager.filterByRange(minPrice, maxPrice);
                break;
                default:
                    System.out.println("Invalid option");
        }
        }
    }