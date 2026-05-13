package service;

import dao.OrderDAO;
import dao.ProductDAO;
import model.Order;
import model.Product;
import model.User;

import java.util.ArrayList;
import java.util.Scanner;

public class CustomerService {

    private ProductDAO productDAO =
            new ProductDAO();

    private ArrayList<Product> cart =
            new ArrayList<>();

    public void customerMenu(User loggedInUser,
                             Scanner sc) {

        while(true) {

            System.out.println(
                    "\n===== CUSTOMER MENU =====");

            System.out.println(
                    "1. View Products");

            System.out.println(
                    "2. Search Products");

            System.out.println(
                    "3. Add To Cart");

            System.out.println(
                    "4. View Cart");

            System.out.println(
                    "5. Checkout");

            System.out.println(
                    "6. View Order History");

            System.out.println(
                    "7. Generate Invoice");

            System.out.println(
                    "8. Logout");

            System.out.print(
                    "Enter Choice: ");

            int customerChoice =
                    sc.nextInt();

            sc.nextLine();

            if(customerChoice == 1) {

                showProducts();
            }

            else if(customerChoice == 2) {

                searchProducts(sc);
            }

            else if(customerChoice == 3) {

                addToCart(sc);
            }

            else if(customerChoice == 4) {

                viewCart();
            }

            else if(customerChoice == 5) {

                checkout(loggedInUser);
            }

            else if(customerChoice == 6) {

                showOrderHistory(loggedInUser);
            }

            else if(customerChoice == 7) {

                generateInvoice(sc,
                        loggedInUser);
            }

            else if(customerChoice == 8) {

                System.out.println(
                        "Customer Logged Out");

                break;
            }

            else {

                System.out.println(
                        "Invalid Choice");
            }
        }
    }

    private void showProducts() {

        System.out.println(
                "\n===== PRODUCT LIST =====");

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

    private void searchProducts(Scanner sc) {

        System.out.print(
                "Enter Product Name: ");

        String keyword =
                sc.nextLine();

        ArrayList<Product> results =
                productDAO.searchProducts(keyword);

        if(results.isEmpty()) {

            System.out.println(
                    "No Products Found");
        }

        else {

            for(Product p : results) {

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

    private void addToCart(Scanner sc) {

        System.out.print(
                "Enter Product ID: ");

        int productId =
                sc.nextInt();

        sc.nextLine();

        Product product =
                productDAO.getProductById(productId);

        if(product != null) {

            if(product.getStock() > 0) {

                cart.add(product);

                System.out.println(
                        "Added To Cart");
            }

            else {

                System.out.println(
                        "Product Out Of Stock");
            }
        }

        else {

            System.out.println(
                    "Product Not Found");
        }
    }

    private void viewCart() {

        System.out.println(
                "\n===== YOUR CART =====");

        double total = 0;

        for(Product p : cart) {

            System.out.println(
                    p.getName() + " | " +
                    p.getPrice()
            );

            total += p.getPrice();
        }

        System.out.println(
                "Total = " + total);
    }

    private void checkout(User loggedInUser) {

        if(cart.isEmpty()) {

            System.out.println(
                    "Cart Is Empty");
        }

        else {

            OrderDAO orderDAO =
                    new OrderDAO();

            boolean ordered =
                    orderDAO.placeOrder(
                            loggedInUser.getId(),
                            cart);

            if(ordered) {

                System.out.println(
                        "Order Placed Successfully");

                cart.clear();
            }

            else {

                System.out.println(
                        "Order Failed");
            }
        }
    }

    private void showOrderHistory(User user) {

        OrderDAO orderDAO =
                new OrderDAO();

        ArrayList<Order> orders =
                orderDAO.getOrdersByUserId(
                        user.getId());

        if(orders.isEmpty()) {

            System.out.println(
                    "No Orders Found");
        }

        else {

            System.out.println(
                    "\n===== ORDER HISTORY =====");

            for(Order order : orders) {

                System.out.println(
                        "\nOrder ID: "
                                + order.getId());

                System.out.println(
                        "Total: "
                                + order.getTotal());

                System.out.println(
                        "Date: "
                                + order.getOrderDate());
            }
        }
    }

    private void generateInvoice(Scanner sc,
                                 User loggedInUser) {

        System.out.print(
                "Enter Order ID: ");

        int orderId =
                sc.nextInt();

        sc.nextLine();

        OrderDAO orderDAO =
                new OrderDAO();

        ArrayList<Product> products =
                orderDAO.getOrderProducts(orderId);

        if(products.isEmpty()) {

            System.out.println(
                    "Invalid Order ID");
        }

        else {

            System.out.println(
                    "\n========= INVOICE =========");

            System.out.println(
                    "Order ID: " + orderId);

            System.out.println(
                    "Customer: "
                            + loggedInUser.getName());

            System.out.println(
                    "\nProducts:");

            System.out.println(
                    "--------------------------------");

            double total = 0;

            for(Product p : products) {

                double subtotal =
                        p.getPrice()
                                * p.getQuantity();

                System.out.println(
                        p.getName()
                                + " x"
                                + p.getQuantity()
                                + " = "
                                + subtotal);

                total += subtotal;
            }

            System.out.println(
                    "--------------------------------");

            System.out.println(
                    "TOTAL = " + total);

            System.out.println(
                    "\nThank You For Shopping");
        }
    }
}