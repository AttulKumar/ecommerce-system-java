package main;

 
import dao.ProductDAO;
import dao.UserDAO;
import model.Product;
import model.User;
import util.ValidationUtil;
import service.CustomerService;

import java.util.ArrayList;
import java.util.Scanner;


// service.msc > MYsql

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserDAO dao = new UserDAO();
 

        while(true) {

            System.out.println("\n===== E-Commerce System =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

                case 1:

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();


                    if(!ValidationUtil.isValidName(name)) {

                        System.out.println(
                                "Invalid Name");

                        break;
                        }

                        
                     if(!ValidationUtil.isValidEmail(email)) {

                                System.out.println(
                                        "Invalid Email");

                                break;
                                }


                    System.out.print("Enter Password: ");
                    String password = sc.nextLine();

                    String role = "customer";
                    
                    

                     if(!ValidationUtil.isValidPassword(password)) {

                                System.out.println(
                                        "Password Must Be At Least 4 Characters");

                                break;
                                }


                    User user =
                            new User(name, email, password, role);

                    boolean status =
                            dao.registerUser(user);

                    if(status) {

                        System.out.println(
                                "Registration Successful");
                    }
                    else {

                        System.out.println(
                                "Registration Failed");
                    }

                    break;

                case 2:

                    System.out.print("Enter Email: ");
                    String loginEmail = sc.nextLine();

                    System.out.print("Enter Password: ");
                    String loginPassword = sc.nextLine();

                    User loggedInUser =
                            dao.loginUser(loginEmail, loginPassword);

                    if(loggedInUser != null) {

                        System.out.println(
                                "\nLogin Successful");

                        System.out.println(
                                "Welcome "
                                + loggedInUser.getName());

                        System.out.println(
                                "Role: "
                                + loggedInUser.getRole());


if("admin".equals(loggedInUser.getRole())) {

    ProductDAO productDAO = new ProductDAO();

    while(true) {

        System.out.println("\n===== ADMIN MENU =====");
        System.out.println("1. Add Product");
        System.out.println("2. View Products");
        System.out.println("3. Search Products");
        System.out.println("4. Logout");

        System.out.print("Enter Choice: ");

        int adminChoice = sc.nextInt();
        sc.nextLine();

        if(adminChoice == 1) {

            System.out.print("Product Name: ");
            String productName = sc.nextLine();

            System.out.print("Category: ");
            String category = sc.nextLine();

            System.out.print("Price: ");
            double price = sc.nextDouble();

            System.out.print("Stock: ");
            int stock = sc.nextInt();
            sc.nextLine();
        

            if(!ValidationUtil.isValidName(productName)) {

                System.out.println(
                        "Invalid Product Name");

                continue;
                }

                
            if(!ValidationUtil.isValidName(category)) {

                System.out.println(
                        "Invalid Category");

                continue;
                }       




            if(!ValidationUtil.isValidPrice(price)) {

                System.out.println(
                        "Invalid Price");

                continue;
                }

            if(!ValidationUtil.isValidStock(stock)) {

                System.out.println(
                        "Invalid Stock");

                continue;
                }



            Product product =
                    new Product(productName,
                                category,
                                price,
                                stock);

            boolean added =
                    productDAO.addProduct(product);

            if(added) {

                System.out.println(
                        "Product Added Successfully");
            }

            else {

                System.out.println(
                        "Failed To Add Product");
            }
        }

        else if(adminChoice == 2) {

            System.out.println("\n===== PRODUCT LIST =====");

            for(Product p :
                    productDAO.getAllProducts()) {

                System.out.println(
                        p.getId() + " | " +
                        p.getName() + " | " +
                        p.getCategory() + " | " +
                        p.getPrice() + " | " +
                        p.getStock()
                );
            }
        }

        else if(adminChoice == 3) {

    System.out.print("Enter Product Name: ");

    String keyword = sc.nextLine();

    ArrayList<Product> searchResults =
            productDAO.searchProducts(keyword);

    if(searchResults.isEmpty()) {

        System.out.println(
                "No Products Found");
    }

    else {

        System.out.println(
                "\n===== SEARCH RESULTS =====");

        for(Product p : searchResults) {

            System.out.println(
                    p.getId() + " | " +
                    p.getName() + " | " +
                    p.getCategory() + " | " +
                    p.getPrice() + " | " +
                    p.getStock()
            );
        }
    }
}


        else if(adminChoice == 4) {

            System.out.println("Admin Logged Out");
            break;
        }

        else {

            System.out.println("Invalid Choice");
        }
    }
}
                    

else if("customer".equals(
        loggedInUser.getRole())) {

    CustomerService customerService =
            new CustomerService();

    customerService.customerMenu(
            loggedInUser,
            sc);
}

}

                    else {

                        System.out.println(
                                "Invalid Email or Password");
                    }

                    break;

                case 3:

                    System.out.println("Thank You");
                    sc.close();
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }
}