package dao;

import db.DBConnection;
import model.Product;
import model.Order;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class OrderDAO {

    public boolean placeOrder(int userId,
                              ArrayList<Product> cart) {

        try {

            Connection con =
                    DBConnection.getConnection();

            double total = 0;

            for(Product p : cart) {

                total += p.getPrice();
            }

            String orderQuery =
                    "INSERT INTO orders(user_id, total) VALUES (?, ?)";

            PreparedStatement orderPs =
                    con.prepareStatement(orderQuery,
                            PreparedStatement.RETURN_GENERATED_KEYS);

            orderPs.setInt(1, userId);
            orderPs.setDouble(2, total);

            int rows =
                    orderPs.executeUpdate();

            if(rows == 0) {

                return false;
            }

            ResultSet generatedKeys =
                    orderPs.getGeneratedKeys();

            int orderId = 0;

            if(generatedKeys.next()) {

                orderId =
                        generatedKeys.getInt(1);
            }

            String itemQuery =
                    "INSERT INTO order_items(order_id, product_id, quantity) VALUES (?, ?, ?)";

            for(Product p : cart) {

                PreparedStatement itemPs =
                        con.prepareStatement(itemQuery);

                itemPs.setInt(1, orderId);
                itemPs.setInt(2, p.getId());
                itemPs.setInt(3, 1);

                itemPs.executeUpdate();


                ProductDAO productDAO = new ProductDAO();

                int newStock = p.getStock() - 1;

                productDAO.updateStock(
                        p.getId(),
                        newStock);
            }

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }


    public ArrayList<Order> getOrdersByUserId(int userId) {

    ArrayList<Order> orderList =
            new ArrayList<>();

    String query =
            "SELECT * FROM orders WHERE user_id = ?";

    try {

        Connection con =
                DBConnection.getConnection();

        PreparedStatement ps =
                con.prepareStatement(query);

        ps.setInt(1, userId);

        ResultSet rs =
                ps.executeQuery();

        while(rs.next()) {

            Order order =
                    new Order();

            order.setId(rs.getInt("id"));
            order.setUserId(rs.getInt("user_id"));
            order.setTotal(rs.getDouble("total"));
            order.setOrderDate(
                    rs.getTimestamp("order_date"));

            orderList.add(order);
        }

    } catch(Exception e){
    System.out.println("Error while processing order data.");
}

    return orderList;
}


public ArrayList<Product> getOrderProducts(int orderId) {

    ArrayList<Product> productList =
            new ArrayList<>();

    String query =
            "SELECT p.*, oi.quantity " +
            "FROM products p " +
            "JOIN order_items oi " +
            "ON p.id = oi.product_id " +
            "WHERE oi.order_id = ?";

    try {

        Connection con =
                DBConnection.getConnection();

        PreparedStatement ps =
                con.prepareStatement(query);

        ps.setInt(1, orderId);

        ResultSet rs =
                ps.executeQuery();

        while(rs.next()) {

            Product product =
                    new Product();

            product.setId(rs.getInt("id"));
            product.setName(rs.getString("name"));
            product.setPrice(rs.getDouble("price"));
            product.setQuantity(
                    rs.getInt("quantity"));

            productList.add(product);
        }

    } catch (Exception e) {

        e.printStackTrace();
    }

    return productList;
}







}
